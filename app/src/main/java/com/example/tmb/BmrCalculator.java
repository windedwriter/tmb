package com.example.tmb;

public class BmrCalculator {
    public static double calcularTMB(double pesoKg, double alturaM) {
        return pesoKg / (alturaM * alturaM);

    }
}