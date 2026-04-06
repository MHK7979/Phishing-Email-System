import java.util.ArrayList;
import java.util.List;

public class ThreatDatabase {

    private List<String> threatKeywords;

    public ThreatDatabase() {
        threatKeywords = new ArrayList<>();
    }

    public void addThreatKeyword(String keyword) {
        threatKeywords.add(keyword.toLowerCase());
    }

    public boolean checkKeyword(String content) {
        String lowerContent = content.toLowerCase();

        for (String keyword : threatKeywords) {
            if (lowerContent.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    public String getMatchedKeyword(String content) {
        String lowerContent = content.toLowerCase();

        for (String keyword : threatKeywords) {
            if (lowerContent.contains(keyword)) {
                return keyword;
            }
        }
        return null;
    }

    public void displayThreats() {
        System.out.println("Threat Keywords in Database: " + threatKeywords);
    }
}