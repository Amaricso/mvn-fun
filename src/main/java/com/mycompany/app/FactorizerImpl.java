package com.mycompany.app;

import java.util.ArrayList;
import java.util.List;

public class FactorizerImpl implements Factorizer {
    @Override
    public List<Integer> factorize(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("illegal negative parameter: n");
        }
        if (n == 0) {
            return List.of(0);
        }
        if (n == 1) {
            return List.of(1);
        }

        int remaining = n;
        List<Integer> factors = new ArrayList<>();

        while (remaining % 2 == 0) {
            factors.add(2);
            remaining /= 2;
        }
        for (int divisor = 3; divisor * divisor <= remaining; divisor += 2) {
            while (remaining % divisor == 0) {
                factors.add(divisor);
                remaining /= divisor;
            }
        }
        if (remaining > 1) {
            factors.add(remaining);
        }
        return factors;
    }

    @Override
    public void run(String[] args) {
        System.out.println("Hello Factorizer!");
        for (String arg : args) {
            int n = Integer.parseInt(arg);
            List<Integer> factors = factorize(n);
            if (n > 1 && factors.size() == 1 && factors.get(0) == n) {
                System.out.println(" - n=" + n + " -> " + factors + " (prime number)");
            } else {
                System.out.println(" - n=" + n + " -> " + factors);
            }
        }
    }
}
