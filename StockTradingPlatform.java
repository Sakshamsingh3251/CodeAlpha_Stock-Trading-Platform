import java.util.Scanner;
import java.util.Map;

public class StockTradingPlatform {
    private User user;
    private StockMarket market;
    private Scanner scanner;

    public StockTradingPlatform() {
        this.market = new StockMarket();
        this.scanner = new Scanner(System.in);
        loadOrCreateUser();
    }
    private void loadOrCreateUser() {
        if (FileManager.userDataExists()) {
            System.out.println("\n--- Loading Saved User ---");
            user = FileManager.loadUser();
        } else {
            System.out.println("\n--- Create New User ---");
            System.out.print("Enter your username: ");
            String username = scanner.nextLine().trim();
            System.out.print("Enter initial cash balance ($): ");
            double initialCash = getDoubleInput();
            
            user = new User("USER001", username, initialCash);
            System.out.println(" New user created successfully!");
        }
    }
    public void run() {
        boolean running = true;
        
        while (running) {
            displayMainMenu();
            System.out.print("Choose an option: ");
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    market.displayMarketData();
                    break;
                case 2:
                    buyStocks();
                    break;
                case 3:
                    sellStocks();
                    break;
                case 4:
                    user.getPortfolio().displayPortfolioSummary(market);
                    break;
                case 5:
                    viewTransactionHistory();
                    break;
                case 6:
                    simulateMarket();
                    break;
                case 7:
                    saveData();
                    break;
                case 8:
                    running = false;
                    System.out.println("\nThank you for using Stock Trading Platform!");
                    saveData();
                    break;
                default:
                    System.out.println("✗ Invalid option. Please try again.");
            }
        }
        scanner.close();
    }
    private void displayMainMenu() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("STOCK TRADING PLATFORM");
        System.out.println("=".repeat(80));
        System.out.println("Logged in as: " + user.getUsername());
        System.out.printf("Cash Balance: $%.2f\n", user.getPortfolio().getCashBalance());
        System.out.printf("Portfolio Value: $%.2f\n", user.getPortfolio().calculatePortfolioValue(market));
        System.out.println("-".repeat(80));
        System.out.println("1. View Market Data");
        System.out.println("2. Buy Stocks");
        System.out.println("3. Sell Stocks");
        System.out.println("4. View Portfolio");
        System.out.println("5. View Transaction History");
        System.out.println("6. Simulate Market Fluctuation");
        System.out.println("7. Save Data");
        System.out.println("8. Exit");
        System.out.println("=".repeat(80));
    }
    private void buyStocks() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("BUY STOCKS");
        System.out.println("=".repeat(80));
        
        market.displayMarketData();
        
        System.out.print("\nEnter stock symbol to buy (e.g., AAPL): ");
        String symbol = scanner.nextLine().trim().toUpperCase();
        
        Stock stock = market.getStock(symbol);
        if (stock == null) {
            System.out.println("✗ Stock not found!");
            return;
        }
        
        System.out.print("Enter quantity to buy: ");
        int quantity = getIntInput();
        
        if (quantity <= 0) {
            System.out.println("✗ Invalid quantity!");
            return;
        }
        
        double totalCost = quantity * stock.getPrice();
        
        if (!user.getPortfolio().canBuy(totalCost)) {
            System.out.printf("✗ Insufficient funds! You need $%.2f but have $%.2f\n", 
                            totalCost, user.getPortfolio().getCashBalance());
            return;
        }
        
        System.out.printf("\nConfirm purchase: %d shares of %s at $%.2f each? Total: $%.2f\n",
                         quantity, symbol, stock.getPrice(), totalCost);
        System.out.print("Confirm (yes/no): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        
        if (confirm.equals("yes")) {
            user.getPortfolio().buyStock(symbol, quantity, stock.getPrice());
            System.out.printf("✓ Successfully bought %d shares of %s!\n", quantity, symbol);
        } else {
            System.out.println("✗ Purchase cancelled.");
        }
    }
    private void sellStocks() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("SELL STOCKS");
        System.out.println("=".repeat(80));
        
        Map<String, Integer> holdings = user.getPortfolio().getStocks();
        if (holdings.isEmpty()) {
            System.out.println("You don't own any stocks.");
            return;
        }
        
        System.out.println("Your Current Holdings:");
        System.out.println("-".repeat(80));
        for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
            if (entry.getValue() > 0) {
                Stock stock = market.getStock(entry.getKey());
                if (stock != null) {
                    System.out.printf("%-8s | Qty: %-4d | Price: $%-8.2f\n", 
                                    entry.getKey(), entry.getValue(), stock.getPrice());
                }
            }
        }
        System.out.println("-".repeat(80));
        
        System.out.print("\nEnter stock symbol to sell: ");
        String symbol = scanner.nextLine().trim().toUpperCase();
        
        int ownedQty = user.getPortfolio().getStockQuantity(symbol);
        if (ownedQty <= 0) {
            System.out.println("✗ You don't own this stock!");
            return;
        }
        
        System.out.print("Enter quantity to sell: ");
        int quantity = getIntInput();
        
        if (quantity <= 0 || quantity > ownedQty) {
            System.out.println("✗ Invalid quantity!");
            return;
        }
        
        Stock stock = market.getStock(symbol);
        double totalAmount = quantity * stock.getPrice();
        
        System.out.printf("\nConfirm sale: %d shares of %s at $%.2f each? Total: $%.2f\n",
                         quantity, symbol, stock.getPrice(), totalAmount);
        System.out.print("Confirm (yes/no): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        
        if (confirm.equals("yes")) {
            user.getPortfolio().sellStock(symbol, quantity, stock.getPrice());
            System.out.printf("✓ Successfully sold %d shares of %s!\n", quantity, symbol);
        } else {
            System.out.println("✗ Sale cancelled.");
        }
    }
    private void viewTransactionHistory() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("TRANSACTION HISTORY");
        System.out.println("=".repeat(80));
        
        var transactions = user.getPortfolio().getTransactionHistory();
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction trans : transactions) {
                System.out.println(trans);
            }
        }
        System.out.println("=".repeat(80));
        
        System.out.print("\nSave transaction history to file? (yes/no): ");
        String response = scanner.nextLine().trim().toLowerCase();
        if (response.equals("yes")) {
            FileManager.saveTransactionHistory(user, "transaction_history.txt");
        }
    }
    private void simulateMarket() {
        System.out.println("\nSimulating market fluctuation...");
        market.simulateMarketFluctuation();
        System.out.println("✓ Market prices updated!");
        market.displayMarketData();
    }
    private void saveData() {
        FileManager.saveUser(user);
    }
    private int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input. Please enter a valid number.");
            return -1;
        }
    }
    private double getDoubleInput() {
        try {
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input. Please enter a valid number.");
            return -1;
        }
    }
    public static void main(String[] args) {
        System.out.println("╔" + "═".repeat(78) + "╗");
        System.out.println("║" + " ".repeat(20) + "WELCOME TO STOCK TRADING PLATFORM" + " ".repeat(26) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝");
        
        StockTradingPlatform platform = new StockTradingPlatform();
        platform.run();
    }
}
