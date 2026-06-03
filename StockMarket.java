import java.util.HashMap;
import java.util.Map;

public class StockMarket {
    private Map<String, Stock> stocks;

   
    public StockMarket() {
        this.stocks = new HashMap<>();
        initializeMarket();
    }

    private void initializeMarket() {
        stocks.put("AAPL", new Stock("AAPL", "Apple Inc.", 195.50));
        stocks.put("GOOGL", new Stock("GOOGL", "Alphabet Inc.", 140.25));
        stocks.put("MSFT", new Stock("MSFT", "Microsoft Corp.", 380.75));
        stocks.put("AMZN", new Stock("AMZN", "Amazon.com Inc.", 175.30));
        stocks.put("TSLA", new Stock("TSLA", "Tesla Inc.", 242.84));
        stocks.put("META", new Stock("META", "Meta Platforms Inc.", 520.40));
        stocks.put("NVDA", new Stock("NVDA", "NVIDIA Corp.", 875.20));
        stocks.put("JPM", new Stock("JPM", "JPMorgan Chase.", 175.50));
    }

    public Stock getStock(String symbol) {
        return stocks.get(symbol.toUpperCase());
    }

    public Map<String, Stock> getAllStocks() {
        return stocks;
    }
    public void updateStockPrice(String symbol, double newPrice) {
        Stock stock = stocks.get(symbol.toUpperCase());
        if (stock != null) {
            stock.setPrice(newPrice);
        }
    }


    public void simulateMarketFluctuation() {
        for (Stock stock : stocks.values()) {
            double changePercent = (Math.random() - 0.5) * 0.1; // -5% to +5%
            double newPrice = stock.getPrice() * (1 + changePercent);
            stock.setPrice(newPrice);
        }
    }
    public void displayMarketData() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("MARKET DATA");
        System.out.println("=".repeat(80));
        System.out.printf("%-8s | %-20s | %-12s | %s\n", "Symbol", "Company Name", "Price", "Change");
        System.out.println("-".repeat(80));
        
        for (Stock stock : stocks.values()) {
            System.out.println(stock);
        }
        System.out.println("=".repeat(80));
    }
}
