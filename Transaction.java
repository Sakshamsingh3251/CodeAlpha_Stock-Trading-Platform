import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public enum TransactionType {
        BUY, SELL
    }

    private String stockSymbol;
    private TransactionType type;
    private int quantity;
    private double pricePerShare;
    private LocalDateTime dateTime;

    public Transaction(String stockSymbol, TransactionType type, int quantity, double pricePerShare) {
        this.stockSymbol = stockSymbol;
        this.type = type;
        this.quantity = quantity;
        this.pricePerShare = pricePerShare;
        this.dateTime = LocalDateTime.now();
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public TransactionType getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPricePerShare() {
        return pricePerShare;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }


    public double getTotalAmount() {
        return quantity * pricePerShare;
    }
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("%s | %-4s | %s | Qty: %-4d | Price: $%-8.2f | Total: $%-10.2f",
                dateTime.format(formatter),type,stockSymbol,quantity,pricePerShare,
                getTotalAmount());
    }
}
