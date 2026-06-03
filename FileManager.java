import java.io.*;
public class FileManager {
    private static final String USER_FILE = "data/user_data.dat";


    public static boolean saveUser(User user) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USER_FILE))) {
            oos.writeObject(user);
            System.out.println(" User data saved successfully!");
            return true;
        } catch (IOException e) {
            System.out.println("✗ Error saving user data: " + e.getMessage());
            return false;
        }
    }

    
    public static User loadUser() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(USER_FILE))) {
            User user = (User) ois.readObject();
            System.out.println(" User data loaded successfully!");
            return user;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(" No saved user data found. Creating new user...");
            return null;
        }
    }

    
    public static boolean userDataExists() {
        return new File(USER_FILE).exists();
    }

    
    public static void saveTransactionHistory(User user, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("data/" + filename))) {
            writer.println("=".repeat(100));
            writer.println("TRANSACTION HISTORY FOR: " + user.getUsername());
            writer.println("=".repeat(100));
            writer.println();

            if (user.getPortfolio().getTransactionHistory().isEmpty()) {
                writer.println("No transactions found.");
            } else {
                for (Transaction trans : user.getPortfolio().getTransactionHistory()) {
                    writer.println(trans.toString());
                }
            }
            writer.println();
            writer.println("=".repeat(100));
            System.out.println("✓ Transaction history saved to: data/" + filename);
        } catch (IOException e) {
            System.out.println("✗ Error saving transaction history: " + e.getMessage());
        }
    }
}
