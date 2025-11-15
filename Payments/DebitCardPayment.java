package Payments;

public class DebitCardPayment  extends CardPayment {


    double availableBalance;  // new field

    public DebitCardPayment(double amount, String currency, String status,
                            String cardNumber, String cardHolderName, String expiryDate,
                            double availableBalance) {
        super(amount, currency, status, cardNumber, cardHolderName, expiryDate);
        this.availableBalance = availableBalance;
    }

    // Override processPayment
    @Override
    public void processPayment() {
        checkSufficientBalance();  // call extra method first
        System.out.println("Debiting from account balance " + this.availableBalance +
                " for amount " + this.amount);
        markAsCompleted();
    }

    // Extra method
    public void checkSufficientBalance() {
        System.out.println("Checking if balance covers amount");
    }


}
