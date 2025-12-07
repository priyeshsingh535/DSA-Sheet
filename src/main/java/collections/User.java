package collections;

import java.util.HashSet;
import java.util.Set;


public class User {
        private String userId;
        private String username;
        private Set<String> followers;
        private Set<String> following;

        public User(String userId, String username) {
            this.userId = userId;
            this.username = username;
            this.followers = new HashSet<>();
            this.following = new HashSet<>();
        }

        public String getUserId() { return userId; }
        public String getUsername() { return username; }
        public Set<String> getFollowers() { return followers; }
        public Set<String> getFollowing() { return following; }
    }

