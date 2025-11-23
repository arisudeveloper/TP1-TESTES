package service;

public class IMCService {

    private final CalculadoraIMC calc;

    public IMCService(CalculadoraIMC calc) {
        this.calc = calc;
    }

    public String classificar(double peso, double altura) {
        double imc = calc.calcular(peso, altura);

        if (imc < 18.5) return "Abaixo do peso";
        if (imc < 25) return "Normal";
        return "Acima do peso";
    }
}
