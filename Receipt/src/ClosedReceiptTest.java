
import exceptions.IsClosedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ClosedReceiptTest {

    private Receipt receipt;

    @BeforeEach
    public void setUp() throws IsClosedException {
        receipt = new Receipt();
        receipt.addLine(new BigDecimal("100"), 2);
        receipt.addTaxes(new BigDecimal("20"));
    }

    @Test
    public void testAddLineClosedReceipt() {
        assertThrows(IsClosedException.class, () -> {
            receipt.addLine(new BigDecimal("200"), 2);
        });
    }

    @Test
    public void testAddTaxesClosedReceipt() {
        assertThrows(IsClosedException.class, () -> {
            receipt.addTaxes(new BigDecimal("20"));
        });
    }

    @Test
    public void testGetTotalClosedReceipt() {
        assertEquals(0, new BigDecimal("240").compareTo(receipt.getTotal()));
    }
}
