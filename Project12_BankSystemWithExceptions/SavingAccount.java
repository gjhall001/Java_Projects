public class SavingAccount extends Account {
    private double interestRate;
    
    public void setInterestRate(double rate) {
        this.interestRate = rate;
    }
    
    public double getInterestRate() {
        return interestRate;
    }
    
    @Override
    public void withdraw(double amount) {
        try {
            if (amount < 0) {
                throw new IllegalAmountException(amount);
            } else if ((super.getBalance() < 500) || ((super.getBalance() - amount) < 500)) {
                throw new NoSufficientFundsException(amount);
            }
            
            super.setBalance(super.getBalance() - amount);
        }
        catch (IllegalAmountException ex) {
            System.out.println("Illegal withdrawal exception: $" + ex.getAmount());
        }
        catch (NoSufficientFundsException ex) {
            System.out.println("Insufficient funds exception: $" + ex.getAmount());
        }        
    }
    
    public void addInterest() {
        double temp = 1 + (interestRate / 100);
        super.setBalance(super.getBalance() * temp);
    }
    
    @Override
    public String toString() {
        return "SA " + super.getId() + " : balance : $" + super.getBalance() + " Interest rate : " + interestRate + "%";
    }
}