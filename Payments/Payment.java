package Payments;

import java.util.Currency;

public class Payment {
    public double amount;
    private String currency;
    public String status;

    public Payment (double amount,String currency,String status){

    this.amount=amount;
    this.currency = currency;
    this.status= status;

    }

     //getters 
    public double getAmount(){
        return amount;
    }
    
    public String getCurrency(){

        return currency;
    }

    public String getStatus(){

        return status;
    }

    //setters

    public void setAmount(double amount){
         this.amount = amount;
    }

    public void setStatus(String status){
        this.status = status;
    }

    public void setCurrency(String currency) {
        this.currency = currency;

    }

         

    public void processPayment(){
        System.out.println("Processing generic payment...");
    }

    public void generateReceipt(){

        System.out.println("Receipt for amount" + this.amount + " currency: " +this.currency);
    }

    public void markAsCompleted(){

        this.status = "completed";

        System.out.println("payment completed");

    }
}
