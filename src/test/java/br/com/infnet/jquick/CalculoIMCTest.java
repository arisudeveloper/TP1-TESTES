package br.com.infnet.jquick;

import br.com.infnet.CalculoIMC;
import net.jqwik.api.*;
import net.jqwik.api.constraints.Positive;

import static org.assertj.core.api.Assertions.assertThat;

public class CalculoIMCTest {

    // exercicio 2 parte 2
    @Property
    void imcNuncaDeveSerNegativo(
            @ForAll @Positive double peso,
            @ForAll @Positive double altura) {

        double imc = CalculoIMC.calcularPeso(peso, altura);
        assertThat(imc).isGreaterThanOrEqualTo(0);
    }

    // exercicio 3 parte 2
    @Provide
    Arbitrary<Double> alturasExtremas() {
        return Arbitraries.of(0.1, 0.5, 3.0, 5.0);
    }

    @Provide
    Arbitrary<Double> pesosExtremos() {
        return Arbitraries.of(1.0, 30.0, 200.0, 400.0);
    }

    @Property
    void imcDeveSerValidoEmCasosExtremos(
            @ForAll("pesosExtremos") double peso,
            @ForAll("alturasExtremas") double altura
    ) {
        double imc = peso / (altura * altura);

        assertThat(imc).isFinite();
        assertThat(imc).isGreaterThan(0);
    }

    // exercicio 4 parte 2
    @Property
    void testIMCComValoresAleatorios(@ForAll double peso, @ForAll double altura) {
        double imc = peso / (altura * altura);
        assertThat(imc).isGreaterThanOrEqualTo(0);
    }

    // exercicio 6 parte 2
    @Property
    void imcEmFaixaPlausivel(
            @ForAll @Positive double p,
            @ForAll @Positive double a
    ) {
        double imc = p / (a * a);
        assertThat(imc).isBetween(5.0, 70.0);
    }

    @Example
    void imcCasoMedio() {
        double p = 70.0;
        double a = 1.75;
        double imc = p / (a * a);
        assertThat(imc).isBetween(5.0, 70.0);
    }

    @Example
    void imcCasoPessoaAlta() {
        double p = 90.0;
        double a = 1.90;
        double imc = p / (a * a);
        assertThat(imc).isLessThan(70.0);
    }

    @Example
    void imcCasoBaixaEstatura() {
        double p = 55.0;
        double a = 1.55;
        double imc = p / (a * a);
        assertThat(imc).isBetween(5.0, 70.0);
    }
}
