import exceptions.DoesNotExistException;
import exceptions.IsClosedException;
import exceptions.IsNotClosedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ClosedReceiptTest {

    private Receipt receipt;
    private ReceiptPrinter printer;

    @BeforeEach
    public void setUp() throws IsClosedException, DoesNotExistException {
        printer = new ReceiptPrinterMock();
        receipt = new Receipt(new ProductsDBStub(), printer);
        receipt.addLine("product1", 2);
        receipt.addTaxes(new BigDecimal("20"));
    }

    @Test
    public void testAddLineClosedReceipt() {
        assertThrows(IsClosedException.class, () -> {
            receipt.addLine("product1", 1);
        });
        assertEquals(0, new BigDecimal("24").compareTo(receipt.getTotal()));
    }

    @Test
    public void testAddTaxesClosedReceipt() {
        assertThrows(IsClosedException.class, () -> {
            receipt.addTaxes(new BigDecimal("20"));
        });
        assertEquals(0, new BigDecimal("24").compareTo(receipt.getTotal()));
    }

    @Test
    public void testGetTotalClosedReceipt() {
        assertEquals(0, new BigDecimal("24").compareTo(receipt.getTotal()));
    }

    @Test
    public void testPrintFormatIsCorrect() throws DoesNotExistException, IsNotClosedException {
        receipt.printReceipt();

        String expected = "Acme S.A.\n" +
                "Lápiz\t2\t10.00\n" +
                "TAXES\t4.00\n" +
                "----------\n" +
                "TOTAL\t24.00\n";

        assertEquals(expected, printer.getOutput());
    }

    @Test
    public void testPrintAnEmptyReceipt() throws IsClosedException, DoesNotExistException, IsNotClosedException {
        ReceiptPrinter emptyPrinter = new ReceiptPrinterMock();
        Receipt emptyReceipt = new Receipt(new ProductsDBStub(), emptyPrinter);
        emptyReceipt.addTaxes(new BigDecimal("20"));

        emptyReceipt.printReceipt();

        String expected = "Acme S.A.\n" +
                "TAXES\t0\n" +
                "----------\n" +
                "TOTAL\t0\n";

        assertEquals(expected, emptyPrinter.getOutput());
    }

    @Test
    public void testPrintNonExistingProduct() throws IsClosedException, DoesNotExistException {
        ProductsDB failingOnPrintDB = new ProductsDBStub() {
            @Override
            public BigDecimal getPrice(String productID) {
                return new BigDecimal("10.00");
            }

            @Override
            public ProductDTO getProduct(String productID) throws DoesNotExistException {
                throw new DoesNotExistException("The product does not exist.");
            }
        };

        Receipt failingReceipt = new Receipt(failingOnPrintDB, new ReceiptPrinterMock());
        failingReceipt.addLine("product1", 2);
        failingReceipt.addTaxes(new BigDecimal("20"));

        assertThrows(DoesNotExistException.class, () -> failingReceipt.printReceipt());
    }
}
