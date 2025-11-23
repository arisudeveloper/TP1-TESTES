package service;

public class CalculadoraIMC {
    public double calcular(double peso, double altura) {
        return peso / (altura * altura);
    }
}
