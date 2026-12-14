package Ex2;

public interface Calculator {
    default int operate(int a,int b){
        return a+b;
    }
}
