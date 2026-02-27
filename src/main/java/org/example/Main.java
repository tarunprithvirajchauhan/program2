package org.example;
public class Main {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            System.out.printf("Hello and welcome!");
            Maths obj = new Maths();
//            double ans = obj.addition();

            double ans = new Maths().addition();
            System.out.println(ans);
        }
    }
}

class Maths {
    float addition() {
        double a = 10, b = 20, c;
        c = a + b;
        return (float) c;
    }
}