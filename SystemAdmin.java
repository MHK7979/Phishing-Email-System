public class SystemAdmin extends User {

    private String adminRole;

    public SystemAdmin(int userId, String name, String emailAddress, String adminRole) {
        super(userId, name, emailAddress);
        this.adminRole = adminRole;
    }

    public void manageUsers() {
        System.out.println("System Admin " + name + " is managing users.");
    }

    public void addThreatKeyword(ThreatDatabase database, String keyword) {
        database.addThreatKeyword(keyword);
        System.out.println("Keyword added to database: " + keyword);
    }

    public void monitorLogs() {
        System.out.println("System Admin " + name + " is monitoring the system.");
    }

    @Override
    public void showRole() {
        System.out.println("Role: System Admin");
    }
}