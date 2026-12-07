// The Cashier can only sell. The Cashier cannot add or delete products.
public class Cashier extends User {

    public Cashier(String username, String password) {
        super(username, password);
    }

    @Override
    public String getRole() { return "Cashier"; }

    @Override
    public boolean canManageProducts() { return false; }
}
