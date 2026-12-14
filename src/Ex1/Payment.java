package Ex1;

public interface Payment {
    void pay();

    default void refund(){
        System.out.println("Default refund flow executed");
    }

    default boolean isValidPayment(){
        return true;
    }
}
