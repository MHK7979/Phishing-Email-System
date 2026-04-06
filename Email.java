public class Email {

    private String sender;
    private String subject;
    private String content;
    private boolean containsLink;

    public Email(String sender, String subject, String content, boolean containsLink) {
        this.sender = sender;
        this.subject = subject;
        this.content = content;
        this.containsLink = containsLink;
    }

    public String getSender() {
        return sender;
    }

    public String getSubject() {
        return subject;
    }

    public String getContent() {
        return content;
    }

    public boolean hasLink() {
        return containsLink;
    }

    public void displayEmail() {
        System.out.println("Sender: " + sender);
        System.out.println("Subject: " + subject);
        System.out.println("Content: " + content);
        System.out.println("Contains Link: " + containsLink);
    }
}