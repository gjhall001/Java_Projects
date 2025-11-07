public class NoSufficientFundsException extends Exception {
    private double amount;
    
    public NoSufficientFundsException(double amount) {
        super("No sufficient funds: " + amount);
        this.amount = amount;
    }
    
    public double getAmount() {
        return amount;
    }
}