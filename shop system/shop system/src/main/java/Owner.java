// The Owner can add and delete products, and can also sell.
public class Owner extends User {

    public Owner(String username, String password) {
        super(username, password);
    }

    @Override
    public String getRole() { return "Owner"; }

    @Override
    public boolean canManageProducts() { return true; }
}
