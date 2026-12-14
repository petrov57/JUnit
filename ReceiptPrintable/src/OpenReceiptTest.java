import exceptions.DoesNotExistException;
import exceptions.IsClosedException;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import exceptions.IsNotClosedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;


public class OpenReceiptTest {

    private Receipt receipt;

    @BeforeEach
    public void setUp() {
        receipt = new Receipt(new ProductsDBStub(), new ReceiptPrinterMock());
    }

    @Test
    public void testAddExistingProduct() throws IsClosedException, DoesNotExistException {
        receipt.addLine("product1", 2);
        assertEquals(0, receipt.getTotal().compareTo(new BigDecimal("20")));
    }

    @Test
    public void testAddNonExistingProduct() {
        assertThrows(DoesNotExistException.class, () -> receipt.addLine("product4", 2));
    }

    @Test
    public void testAddMultipleExistingProduct() throws IsClosedException, DoesNotExistException {
        receipt.addLine("product1", 2);
        receipt.addLine("product2", 1);
        assertEquals(0, receipt.getTotal().compareTo(new BigDecimal("40")));
    }

    @Test
    public void testAddTaxesOpenReceipt() throws IsClosedException, DoesNotExistException {
        receipt.addLine("product1", 2);
        receipt.addLine("product2", 1);
        receipt.addTaxes(new BigDecimal("20"));

        assertEquals(0, receipt.getTotal().compareTo(new BigDecimal("48")));
    }

    @Test
    public void testAddZeroTaxesOpenReceipt() throws IsClosedException, DoesNotExistException {
        receipt.addLine("product1", 2);
        receipt.addTaxes(BigDecimal.ZERO);

        assertEquals(0, receipt.getTotal().compareTo(new BigDecimal("20")));
    }

    @Test
    public void testGetTotalEmptyReceipt() {
        assertEquals(0, receipt.getTotal().compareTo(BigDecimal.ZERO));
    }

    @Test
    public void addNonExistingProductDoesNotModifyTotal() throws IsClosedException, DoesNotExistException {
        receipt.addLine("product1", 2);
        assertThrows(DoesNotExistException.class, () -> receipt.addLine("product4", 1));
        assertEquals(0, receipt.getTotal().compareTo(new BigDecimal("20")));
    }

    @Test
    public void testPrintEmptyOpenReceiptThrowsException() {
        assertThrows(IsNotClosedException.class, () -> receipt.printReceipt());
    }

    @Test
    public void testPrintOpenReceiptWithLinesThrowsException() throws IsClosedException, DoesNotExistException {
        receipt.addLine("product1", 2);
        assertThrows(IsNotClosedException.class, () -> receipt.printReceipt());
    }

}
