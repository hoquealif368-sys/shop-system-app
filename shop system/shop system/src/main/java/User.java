// ABSTRACT parent class. Owner and Cashier extend it.
public abstract class User {
    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }

    public boolean checkPassword(String attempt) {
        return password.equals(attempt);
    }

    // Every child class must write these two methods.
    public abstract String getRole();
    public abstract boolean canManageProducts();
}
