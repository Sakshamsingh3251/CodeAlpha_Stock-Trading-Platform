
public class Stock {
    private String symbol;      
    private String name;        
    private double price;       
    private double previousPrice; 


    public Stock(String symbol, String name, double price) {
        this.symbol = symbol;
        this.name = name;
        this.price = price;
        this.previousPrice = price;
    }

    
    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getPreviousPrice() {
        return previousPrice;
    }

    public void setPrice(double newPrice) {
        this.previousPrice = this.price;
        this.price = newPrice;
    }

    public double getPriceChangePercent() {
        if (previousPrice == 0) return 0;
        return ((price - previousPrice) / previousPrice) * 100;
    }
    @Override
    public String toString() {
        double change = getPriceChangePercent();
        String changeStr = String.format("%+.2f%%", change);
        return String.format("%-8s | %-20s | $%-10.2f | %s", 
                             symbol, name, price, changeStr);
    }
}
