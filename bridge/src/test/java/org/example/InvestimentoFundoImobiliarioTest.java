package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvestimentoFundoImobiliarioTest {

    @Test
    void deveRetornarRendimentoInvestimentoFundoImobiliarioContaBase() {
        InvestimentoFundoImobiliario investimentoFundoImobiliario = new InvestimentoFundoImobiliario(1000.0, new ContaBase(), 0.15);
        assertEquals(1150.0, investimentoFundoImobiliario.calcularRendimentoTotal());
    }

    @Test
    void deveRetornarRendimentoInvestimentoFundoImobiliarioContaPrata() {
        InvestimentoFundoImobiliario investimentoFundoImobiliario = new InvestimentoFundoImobiliario(1000.0, new ContaPrata(), 0.15);
        assertEquals(1610.0, investimentoFundoImobiliario.calcularRendimentoTotal());
    }

    @Test
    void deveRetornarRendimentoInvestimentoFundoImobiliarioContaOuro() {
        InvestimentoFundoImobiliario investimentoFundoImobiliario = new InvestimentoFundoImobiliario(1000.0, new ContaOuro(), 0.15);
        assertEquals(2070.0, investimentoFundoImobiliario.calcularRendimentoTotal());
    }

    @Test
    void deveRetornarRendimentoInvestimentoFundoImobiliarioContaPlatinum() {
        InvestimentoFundoImobiliario investimentoFundoImobiliario = new InvestimentoFundoImobiliario(1000.0, new ContaPlatinum(), 0.15);
        assertEquals(2530.0, investimentoFundoImobiliario.calcularRendimentoTotal());
    }
}