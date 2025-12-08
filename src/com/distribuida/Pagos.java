package com.distribuida;

public class Pagos {
    public interface Payment {
        double getAmount();
        String getMethodName();
    }

}
