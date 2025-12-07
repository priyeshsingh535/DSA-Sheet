package collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class SocialMediaPlatform {
    private Map<String, User> users;
    private List<Post> posts;

    public SocialMediaPlatform() {
        this.users = new HashMap<>();
        this.posts = new ArrayList<>();
    }

    public String registerUser(String userId, String username) {
        if (users.containsKey(userId)) {
            throw new IllegalArgumentException("User ID already exists!");
        }
        users.put(userId, new User(userId, username));
        return username + " Registered!!";
    }

    public String uploadPost(String userId, String content) {
        validateUser(userId);
        Post post = new Post(userId, content);
        posts.add(post);
        return "Upload Successful with post id: " + post.getPostId();
    }

    public String interactWithUser(String interactionType, String userId1, String userId2) {
        validateUser(userId1);
        validateUser(userId2);
        User user1 = users.get(userId1);
        User user2 = users.get(userId2);

        switch (interactionType.toUpperCase()) {
            case "FOLLOW":
                user1.getFollowing().add(userId2);
                user2.getFollowers().add(userId1);
                return "Followed " + user2.getUsername() + "!!";
            case "UNFOLLOW":
                user1.getFollowing().remove(userId2);
                user2.getFollowers().remove(userId1);
                return "Unfollowed " + user2.getUsername() + "!!";
            default:
                throw new IllegalArgumentException("Invalid interaction type!");
        }
    }

    public List<String> showFeed(String userId) {
        validateUser(userId);
        User currentUser = users.get(userId);
        List<String> feed = new ArrayList<>();

        List<Post> sortedPosts = new ArrayList<>(posts);
        sortedPosts.sort((p1, p2) -> {
            boolean p1IsFollowed = currentUser.getFollowing().contains(p1.getUserId());
            boolean p2IsFollowed = currentUser.getFollowing().contains(p2.getUserId());

            if (p1IsFollowed != p2IsFollowed) {
                return p2IsFollowed ? 1 : -1;
            }
            return p2.getTimestamp().compareTo(p1.getTimestamp());
        });

        for (Post post : sortedPosts) {
            User postUser = users.get(post.getUserId());
            feed.add(String.format(
                    "UserName - %s\nPost - %s\nPost time - %s\n",
                    postUser.getUsername(),
                    post.getContent(),
                    post.getTimestamp()
            ));
        }

        return feed;
    }

    private void validateUser(String userId) {
        if (!users.containsKey(userId)) {
            throw new IllegalArgumentException("User not found!");
        }
    }
}

