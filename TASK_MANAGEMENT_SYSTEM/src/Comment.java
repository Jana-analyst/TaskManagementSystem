import java.time.Instant;

public class Comment {

    private final String author;
    private final String text;
    private final Instant timestamp;

    public Comment(String author, String text) {
        this.author = author;
        this.text = text;
        this.timestamp = Instant.now();
    }

    public String getAuthor() {
        return author;
    }

    public String getText() {
        return text;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "[" + timestamp + "] " + author + ": " + text;
    }
}