package com.mycompany.app;

import java.util.List;

public interface Factorizer {
    static Factorizer getInstance() {
        return new FactorizerImpl();
    }

    List<Integer> factorize(int n);

    void run(String[] args);
}
