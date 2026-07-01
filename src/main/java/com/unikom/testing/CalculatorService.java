package com.unikom.testing;

public class CalculatorService {

    // Menggabungkan add() lalu multiply()
    public int addThenMultiply(int a, int b, int multiplier) {
        int sum = SESimpleAdd.add(a, b);
        return SESimpleAdd.multiply(sum, multiplier);
    }

    // Menggabungkan subtract() lalu add()
    public int subtractThenAdd(int a, int b, int c) {
        int diff = SESimpleAdd.subtract(a, b);
        return SESimpleAdd.add(diff, c);
    }

    // Menggabungkan AddString() (parsing) lalu multiply()
    public int processStringOperation(String s1, String s2, int multiplier) {
        SESimpleAdd calculator = new SESimpleAdd();
        int sum = calculator.AddString(s1, s2);
        return SESimpleAdd.multiply(sum, multiplier);
    }
}
