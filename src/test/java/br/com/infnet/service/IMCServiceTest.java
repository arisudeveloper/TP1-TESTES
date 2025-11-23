package br.com.infnet.service;

import service.CalculadoraIMC;
import service.IMCService;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

public class IMCServiceTest {

    @Test
    public void testClassificacaoComMock() {
        CalculadoraIMC calculadora = mock(CalculadoraIMC.class);

        when(calculadora.calcular(80, 1.80)).thenReturn(24.69);

        IMCService service = new IMCService(calculadora);

        String resultado = service.classificar(80, 1.80);

        assertThat(resultado).isEqualTo("Normal");

        verify(calculadora).calcular(80, 1.80);
    }
}
