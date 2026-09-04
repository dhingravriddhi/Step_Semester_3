package main.java.ClassesandInheritance.class_problems;

public class feeaccount {
    public void pay(){
        System.out.println("paid in one go(day-scholar account)");
    }
}
class hostelfeeaccount extends feeaccount{
    public void pay(){
        System.out.println("paid in two installments (hostel account)");
    }}

class batch{
    static int hcount=0;
    static int dcount=0;
    static double amount=6000;
    static void processpayment(feeaccount account,double amount){
        if (account instanceof feeaccount){
            account.pay();
            hcount++;
        }
        else{
            account.pay();
            dcount++;
        }

    }
public static void main(String[] args){
    feeaccount[] accounts ={
        new feeaccount(),
        new feeaccount(),
        new hostelfeeaccount(),
        new hostelfeeaccount()
    };
    for(feeaccount account: accounts){
        processpayment(account,amount);
    }
}}

    

