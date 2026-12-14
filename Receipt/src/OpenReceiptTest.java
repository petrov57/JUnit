
import exceptions.IsClosedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OpenReceiptTest {

    private Receipt receipt;

    @BeforeEach
    public void setUp() {
        receipt = new Receipt();
    }

    @Test
    public void testAddLineOpenReceipt() throws IsClosedException {
        receipt.addLine(new BigDecimal("100"), 2);

        assertEquals(0, new BigDecimal("200").compareTo(receipt.getTotal()));
    }

    @Test
    public void testMultipleLinesOpenReceipt() throws IsClosedException {
        receipt.addLine(new BigDecimal("100"), 2);
        receipt.addLine(new BigDecimal("200"), 2);
        receipt.addLine(new BigDecimal("400"), 1);

        assertEquals(0, new BigDecimal("1000").compareTo(receipt.getTotal()));
    }

    @Test
    public void testAddTaxesOpenReceipt() throws IsClosedException {
        receipt.addLine(new BigDecimal("100"), 2);
        receipt.addLine(new BigDecimal("200"), 2);
        receipt.addLine(new BigDecimal("400"), 1);

        receipt.addTaxes(new BigDecimal("20"));

        assertEquals(0, new BigDecimal("1200").compareTo(receipt.getTotal()));
    }

    @Test
    public void testAddTaxesEmptyReceipt () throws IsClosedException {
        receipt.addTaxes(new BigDecimal("20"));
        assertEquals(0, new BigDecimal("0").compareTo(receipt.getTotal()));
    }

    @Test
    public void testAddZeroTaxesOpenReceipt() throws IsClosedException {
        receipt.addLine(new BigDecimal("100"), 2);
        receipt.addLine(new BigDecimal("200"), 2);
        receipt.addLine(new BigDecimal("400"), 1);

        receipt.addTaxes(BigDecimal.ZERO);

        assertEquals(0, new BigDecimal("1000").compareTo(receipt.getTotal()));
    }

    @Test
    public void testGetTotalEmptyReceipt() {
        assertEquals(0, BigDecimal.ZERO.compareTo(receipt.getTotal()));
    }

    @Test
    public void testDecimalPricesOpenReceipt() throws IsClosedException {
        receipt.addLine(new BigDecimal("10.50"), 2);
        receipt.addLine(new BigDecimal("5.25"), 3);

        receipt.addTaxes(new BigDecimal("21"));

        assertEquals(0, new BigDecimal("44.4675").compareTo(receipt.getTotal()));
    }


}
