
package com.mycompany.calculadora_testunitario;

public class Calculadora {
    private double ValorA;
    private double ValorB;

    public Calculadora() {
        this.ValorA = 0;
        this.ValorB = 0;
    }

    public Calculadora(double valorA, double valorB) {
        this.ValorA = valorA;
        this.ValorB = valorB;
    }

   
    public double getValorA() {
        return ValorA;
    }

    public double getValorB() {
        return ValorB;
    }

    // Setters
    public void setValorA(double valorA) {
        this.ValorA = ValorA;
    }

    public void setValorB(double valorB) {
        this.ValorB = ValorB;
    }

    public double getSoma() {
        return ValorA + ValorB;
    }

    public double getDiferenca() {
        return ValorA - ValorB;
    }

    public double getProduto() {
        return ValorA * ValorB;
    }

    public double getQuociente() {
        if (ValorB != 0) {
            return ValorA / ValorB;
        } else {
            throw new ArithmeticException("Divisão por zero!");
        }
    }
}

