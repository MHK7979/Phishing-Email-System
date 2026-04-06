public class EmailScanner {

    private ThreatDatabase threatDatabase;
    private static int reportCounter = 1;

    public EmailScanner(ThreatDatabase threatDatabase) {
        this.threatDatabase = threatDatabase;
    }

    public EmailReport scanEmail(Email email) {
        String content = email.getContent();
        String matchedKeyword = threatDatabase.getMatchedKeyword(content);

        if (matchedKeyword != null || email.hasLink()) {
            String summary;

            if (matchedKeyword != null) {
                summary = "Suspicious email detected with malicious keyword: " + matchedKeyword;
            } else {
                summary = "Suspicious email detected because it contains a link.";
            }

            return new EmailReport(
                    reportCounter++,
                    "HIGH",
                    "Phishing Detected",
                    summary
            );
        }

        return new EmailReport(
                reportCounter++,
                "LOW",
                "Safe",
                "No phishing indicators detected."
        );
    }
}