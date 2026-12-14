import exceptions.DoesNotExistException;
import exceptions.IsClosedException;
import exceptions.IsNotClosedException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Receipt {
    private BigDecimal total = BigDecimal.ZERO;
    private BigDecimal taxes = BigDecimal.ZERO;
    private boolean closed = false;

    private ProductsDB productsDB;
    private ReceiptPrinter printer;
    private List<ReceiptLine> lines = new ArrayList<>();

    private static class ReceiptLine {
        String productID;
        int quantity;

        ReceiptLine(String productID, int quantity) {
            this.productID = productID;
            this.quantity = quantity;
        }
    }

    public Receipt(ProductsDB productsDB, ReceiptPrinter printer) {
        this.productsDB = productsDB;
        this.printer = printer;
    }

    public void addLine(String productID, int numUnits) throws IsClosedException, DoesNotExistException {
        if (closed) {
            throw new IsClosedException("Receipt is already closed");
        }
        BigDecimal pricePerUnit = productsDB.getPrice(productID);
        BigDecimal lineTotal = pricePerUnit.multiply(BigDecimal.valueOf(numUnits));
        total = total.add(lineTotal);
        lines.add(new ReceiptLine(productID, numUnits));
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException {
        if (closed) {
            throw new IsClosedException("Receipt is already closed");
        }
        taxes = total.multiply(percent).divide(new BigDecimal("100"));
        total = total.add(taxes);
        closed = true;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void printReceipt() throws DoesNotExistException, IsNotClosedException {
        if (!closed) {
            throw new IsNotClosedException("Receipt is not closed");
        }

        printer.init();
        for (ReceiptLine line : lines) {
            ProductDTO product = productsDB.getProduct(line.productID);
            printer.addProduct(product.getDescription(), line.quantity, product.getPrice());
        }
        printer.addTaxes(taxes);
        printer.print(total);
    }
}