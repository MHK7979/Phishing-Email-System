public class Main {

    public static void main(String[] args) {

        System.out.println("Cybersecurity Email Analysis System Started");
        System.out.println();

        ThreatDatabase database = new ThreatDatabase();

        SystemAdmin admin = new SystemAdmin(
                1,
                "Ali",
                "ali@system.com",
                "System Admin"
        );

        CybersecurityAnalyst analyst = new CybersecurityAnalyst(
                2,
                "Sara",
                "sara@security.com",
                "Security Operations",
                "Senior Analyst"
        );

        admin.login();
        admin.showRole();
        admin.monitorLogs();

        admin.addThreatKeyword(database, "verify");
        admin.addThreatKeyword(database, "password");
        admin.addThreatKeyword(database, "bank");
        admin.addThreatKeyword(database, "urgent");
        admin.addThreatKeyword(database, "click");

        System.out.println();

        analyst.login();
        analyst.showRole();

        System.out.println();
        System.out.println("Scanning email...");

        Email suspiciousEmail = new Email(
                "attacker@phishing.com",
                "Account Verification Required",
                "Click this link urgently to verify your bank password",
                true
        );

        suspiciousEmail.displayEmail();

        System.out.println();

        EmailScanner scanner = new EmailScanner(database);
        EmailReport report = scanner.scanEmail(suspiciousEmail);

        System.out.println("Generating email report...");
        report.displayReport();

        System.out.println();

        analyst.analyseReport(report);
        analyst.classifyThreat(report);

        System.out.println();

        Lesson lesson = new Lesson(101, "Phishing Awareness Basics", "Email Security");
        lesson.startLesson();
        lesson.completeLesson();

        System.out.println();

        SimulationExercise simulation = new SimulationExercise(201, "Medium");
        simulation.startSimulation();
        simulation.evaluateResponse();

        System.out.println();

        analyst.logout();
        admin.logout();
    }
}