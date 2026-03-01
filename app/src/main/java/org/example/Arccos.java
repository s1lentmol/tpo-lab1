package org.example;

public class Arccos {
    
    private static final double PI = 3.14159265358979323846;

    public static double arccos(double x, double epsilon) {
        if (x < -1 || x > 1) {
            throw new IllegalArgumentException("Argument x must be in range [-1, 1]");
        }
        if (x == 1) return 0.0;
        if (x == -1) return PI;

        double term = x;
        double sum = x;
        int n = 1;
        
        while (Math.abs(term) > epsilon) {
            term = term * x * x * (2 * n - 1) * (2 * n - 1) / ((2.0 * n) * (2.0 * n + 1));
            sum += term;
            n++;
            
            if (n > 10000) break; 
        }

        return (PI / 2) - sum;
    }
    
    public static double arccos(double x) {
        return arccos(x, 1e-10);
    }
}
