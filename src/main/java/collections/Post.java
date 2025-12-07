package collections;

import java.util.Date;

public class Post implements Comparable<Post>{
    private String postId;
    private String userId;
    private String content;
    private Date timestamp;
    private static int postCounter = 0;

    public Post(String userId, String content) {
        this.postId = String.format("%03d", ++postCounter);
        this.userId = userId;
        this.content = content;
        this.timestamp = new Date();
    }

    public String getPostId() { return postId; }
    public String getUserId() { return userId; }
    public String getContent() { return content; }
    public Date getTimestamp() { return timestamp; }

    @Override
    public int compareTo(Post other) {
        return other.timestamp.compareTo(this.timestamp);
    }
}
