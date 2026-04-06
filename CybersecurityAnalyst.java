public class CybersecurityAnalyst extends User {

    private String department;
    private String analystLevel;

    public CybersecurityAnalyst(int userId, String name, String emailAddress,
                                String department, String analystLevel) {
        super(userId, name, emailAddress);
        this.department = department;
        this.analystLevel = analystLevel;
    }

    public void analyseReport(EmailReport report) {
        System.out.println(name + " is analysing report ID: " + report.getReportId());
    }

    public void classifyThreat(EmailReport report) {
        System.out.println("Threat classification result: " + report.getRiskLevel());
    }

    @Override
    public void showRole() {
        System.out.println("Role: Cybersecurity Analyst");
    }
}