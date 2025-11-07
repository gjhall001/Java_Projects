public class IllegalAmountException extends Exception {
    private double amount;
    
    public IllegalAmountException(double amount) {
        super("Illegal amount exception: " + amount);
        this.amount = amount;
    }
        
    public double getAmount() {
        return amount;
    }
}