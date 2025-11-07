public class CheckingAccount extends Account {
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
    
    @Override
    public String toString() {
        return "CA " + super.getId() + " : balance : $" + super.getBalance();
    }
}