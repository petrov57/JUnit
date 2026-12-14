import exceptions.DoesNotExistException;
import exceptions.IsClosedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ClosedReceiptTest {

    private Receipt receipt;

    @BeforeEach
    public void setUp() throws IsClosedException, DoesNotExistException {
        receipt = new Receipt(new ProductsDBStub());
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

}
