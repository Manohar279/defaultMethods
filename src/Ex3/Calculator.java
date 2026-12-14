package Ex3;

public interface Calculator {
    default int operate(int a,int b){
        return a+b;
    }
}
