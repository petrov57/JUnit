import exceptions.DoesNotExistException;
import java.math.BigDecimal;

public class ProductsDBStub extends ProductsDB{

    @Override
    public BigDecimal getPrice(String productID) throws DoesNotExistException {
        switch (productID){
            case "product1":
                return new BigDecimal("10.00");
            case "product2":
                return new BigDecimal("20.00");
            case "product3":
                return new BigDecimal("30.00");
            default:
                throw new DoesNotExistException("The product does not exist.");
        }
    }
}
