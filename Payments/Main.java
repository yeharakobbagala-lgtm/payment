import Payments.Payment;
import Payments.CashOnDelivery;
import Payments.BankTransfer;
import Payments.CardPayment;
import Payments.CreditCardPayment;
import Payments.DebitCardPayment;


public class Main {

    public static void main(String[] args) {

        Payment customer1 = new Payment(200.00, "LKR", "pending");

        customer1.processPayment();
        customer1.generateReceipt();
        System.out.println(customer1.getStatus());
        customer1.markAsCompleted();
        System.out.println(customer1.getCurrency());
        customer1.setCurrency("yuro");
        System.out.println(customer1.getCurrency());

        CashOnDelivery oder1 =  new CashOnDelivery(300,"LKR","pending","biyagama");

        oder1.processPayment() ;
        oder1.generateReceipt();


        BankTransfer bill1 = new BankTransfer(300,"LKR","PENDING","HNB","263783","456");

        bill1.processPayment();
        bill1.generateReceipt();


        CardPayment card1 = new CardPayment(300,"LKR","COMPLTED","23564","YEHARA","22/29");

        card1.processPayment();
        card1.validateCard();

        CreditCardPayment creditCard1 = new CreditCardPayment(300,"LKR","COMPLTED","23564","YEHARA","22/29",5000.0);

          creditCard1.processPayment();
         creditCard1.applyInterest();

        DebitCardPayment debitCard1 = new DebitCardPayment(
                300, "LKR", "PENDING", "98765", "YEHARA", "12/29", 1000.0
        );

        debitCard1.processPayment();
        System.out.println("Status: " + debitCard1.status);  // access directly
    }
}









