import exceptions.DoesNotExistException;
import exceptions.IsClosedException;

import java.math.BigDecimal;

public class Receipt {
    private BigDecimal total = BigDecimal.ZERO;
    private boolean closed = false;

    private ProductsDB productsDB;

    public Receipt(ProductsDB productsDB) {
        this.productsDB = productsDB;
    }

    public void addLine(String productID, int numUnits) throws IsClosedException, DoesNotExistException {
        if (closed) {
            throw new IsClosedException("Receipt is already closed");
        }
        BigDecimal pricePerUnit = productsDB.getPrice(productID);
        BigDecimal lineTotal = pricePerUnit.multiply(BigDecimal.valueOf(numUnits));
        total = total.add(lineTotal);
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException {
        if (closed) {
            throw new IsClosedException("Receipt is already closed");
        }
        BigDecimal tax = total.multiply(percent).divide(new BigDecimal("100"));
        total = total.add(tax);
        closed = true;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
