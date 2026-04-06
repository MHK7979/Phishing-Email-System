public class EmailReport {

    private int reportId;
    private String riskLevel;
    private String status;
    private String summary;

    public EmailReport(int reportId, String riskLevel, String status, String summary) {
        this.reportId = reportId;
        this.riskLevel = riskLevel;
        this.status = status;
        this.summary = summary;
    }

    public int getReportId() {
        return reportId;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public String getStatus() {
        return status;
    }

    public String getSummary() {
        return summary;
    }

    public void displayReport() {
        System.out.println("Email Report");
        System.out.println("Report ID: " + reportId);
        System.out.println("Risk Level: " + riskLevel);
        System.out.println("Status: " + status);
        System.out.println("Summary: " + summary);
    }
}