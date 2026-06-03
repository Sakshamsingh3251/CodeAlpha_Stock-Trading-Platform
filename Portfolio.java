import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class Portfolio implements Serializable {
    private static final long serialVersionUID = 1L;

    private double cashBalance;     
    private Map<String, Integer> stocks; 
    private List<Transaction> transactionHistory; 
    public Portfolio(double initialCash) {
        this.cashBalance = initialCash;
        this.stocks = new HashMap<>();
        this.transactionHistory = new ArrayList<>();
    }

    public double getCashBalance() {
        return cashBalance;
    }

    public Map<String, Integer> getStocks() {
        return stocks;
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }
    public int getStockQuantity(String symbol) {
        return stocks.getOrDefault(symbol, 0);
    }
    public boolean canBuy(double cost) {
        return cashBalance >= cost;
    }

    public void buyStock(String symbol, int quantity, double pricePerShare) {
        double totalCost = quantity * pricePerShare;
        cashBalance -= totalCost;
        
        int currentQty = stocks.getOrDefault(symbol, 0);
        stocks.put(symbol, currentQty + quantity);
        
        transactionHistory.add(new Transaction(symbol, Transaction.TransactionType.BUY, quantity, pricePerShare));
    }

    public void sellStock(String symbol, int quantity, double pricePerShare) {
        double totalAmount = quantity * pricePerShare;
        cashBalance += totalAmount;
        
        int currentQty = stocks.getOrDefault(symbol, 0);
        stocks.put(symbol, currentQty - quantity);
        
        transactionHistory.add(new Transaction(symbol, Transaction.TransactionType.SELL, quantity, pricePerShare));
    }

    public double calculatePortfolioValue(StockMarket market) {
        double stocksValue = 0;
        for (Map.Entry<String, Integer> entry : stocks.entrySet()) {
            Stock stock = market.getStock(entry.getKey());
            if (stock != null) {
                stocksValue += stock.getPrice() * entry.getValue();
            }
        }
        return stocksValue + cashBalance;
    }

   
    public double getHoldingsValue(StockMarket market) {
        double value = 0;
        for (Map.Entry<String, Integer> entry : stocks.entrySet()) {
            Stock stock = market.getStock(entry.getKey());
            if (stock != null) {
                value += stock.getPrice() * entry.getValue();
            }
        }
        return value;
    }
    public void displayPortfolioSummary(StockMarket market) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("PORTFOLIO SUMMARY");
        System.out.println("=".repeat(80));
        System.out.printf("Cash Balance: $%.2f\n", cashBalance);
        System.out.printf("Holdings Value: $%.2f\n", getHoldingsValue(market));
        System.out.printf("Total Portfolio Value: $%.2f\n", calculatePortfolioValue(market));
        System.out.println("=".repeat(80));
        
        if (!stocks.isEmpty()) {
            System.out.println("\nCurrent Holdings:");
            System.out.println("-".repeat(80));
            for (Map.Entry<String, Integer> entry : stocks.entrySet()) {
                Stock stock = market.getStock(entry.getKey());
                if (stock != null && entry.getValue() > 0) {
                    double value = stock.getPrice() * entry.getValue();
                    System.out.printf("%-8s | %-20s | Qty: %-4d | Price: $%-8.2f | Value: $%-10.2f\n",
                            stock.getSymbol(),
                            stock.getName(),
                            entry.getValue(),
                            stock.getPrice(),
                            value);
                }
            }
            System.out.println("-".repeat(80));
        } else {
            System.out.println("\nNo stocks in portfolio.");
        }
    }
}
