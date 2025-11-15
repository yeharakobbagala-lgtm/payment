package Payments;

public class CashOnDelivery extends Payment{

    String deliveryAddress;

    public CashOnDelivery(double amount,String currency,String status,String deliveryAddress){
        super(amount,currency,status);
        this.deliveryAddress=deliveryAddress;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing generic payment...");
        System.out.println("Cash will be collected at delivery address: " + this.deliveryAddress);


    }


}
