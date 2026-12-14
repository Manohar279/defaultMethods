package defaultMethodImplementation;

public interface MyInterface {
    default void print(){
        System.out.println("This is the default method");
    }

}
