// Our own exception: used when the shop does not have enough stock.
public class OutOfStockException extends Exception {
    public OutOfStockException(String message) {
        super(message);
    }
}
