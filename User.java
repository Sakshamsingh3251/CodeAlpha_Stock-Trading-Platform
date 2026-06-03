import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private String userId;
    private String username;
    private Portfolio portfolio;

    public User(String userId, String username, double initialCash) {
        this.userId = userId;
        this.username = username;
        this.portfolio = new Portfolio(initialCash);
    }

    public String getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }
    @Override
    public String toString() {
        return String.format("User: %s (ID: %s)", username, userId);
    }
}
