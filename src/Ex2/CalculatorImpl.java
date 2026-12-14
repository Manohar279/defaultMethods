package Ex2;

public class CalculatorImpl implements Calculator,Calculator1{

    @Override
    public int operate(int a, int b) {
        return Calculator1.super.operate(a, b);
    }
}
