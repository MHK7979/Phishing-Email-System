public abstract class User {

    protected int userId;
    protected String name;
    protected String emailAddress;

    public User(int userId, String name, String emailAddress) {
        this.userId = userId;
        this.name = name;
        this.emailAddress = emailAddress;
    }

    public void login() {
        System.out.println(name + " logged into the system.");
    }

    public void logout() {
        System.out.println(name + " logged out of the system.");
    }

    public String getName() {
        return name;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public abstract void showRole();
}