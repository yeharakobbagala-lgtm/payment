package Payments;

public class CardPayment extends Payment {

    String cardNumber;
    String cardHolderName;
    String expiryDate;

    public CardPayment(double amount,String currency,String status, String cardNumber,String cardHolderName, String expiryDate){
        super(amount,currency,status);

              this.cardNumber= cardNumber;
              this.cardHolderName=cardHolderName;
              this.expiryDate=expiryDate;
    }

    @Override
    public void processPayment() {

        super.processPayment();
        System.out.println("Authorizing card payment for " + this.cardHolderName + " ...");

    }

    public void validateCard() {
        System.out.println("Validating card number format...");

    }



}
