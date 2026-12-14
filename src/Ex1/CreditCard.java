package Ex1;

public class CreditCard implements Payment{
    @Override
    public void pay(){
        System.out.println("CC payment");
    }

    @Override
    public void refund(){
        System.out.println("CC Refund flow executed");
    }
}
