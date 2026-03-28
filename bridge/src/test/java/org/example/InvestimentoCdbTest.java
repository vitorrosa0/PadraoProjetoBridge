package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvestimentoCdbTest {

    @Test
    void deveRetornarRendimentoInvestimentoCdbComContaBase() {
        InvestimentoCdb investimentoCdb = new InvestimentoCdb(1000.0, new ContaBase());
        assertEquals(1000.0, investimentoCdb.calcularRendimentoTotal());
    }

    @Test
    void deveRetornarRendimentoInvestimentoCdbComContaPrata() {
        InvestimentoCdb investimentoCdb = new InvestimentoCdb(1000.0, new ContaPrata());
        assertEquals(1400.0, investimentoCdb.calcularRendimentoTotal());
    }

    @Test
    void deveRetornarRendimentoInvestimentoCdbComContaOuro() {
        InvestimentoCdb investimentoCdb = new InvestimentoCdb(1000.0, new ContaOuro());
        assertEquals(1800.0, investimentoCdb.calcularRendimentoTotal());
    }

    @Test
    void deveRetornarRendimentoInvestimentoCdbComContaPlatinum() {
        InvestimentoCdb investimentoCdb = new InvestimentoCdb(1000.0, new ContaPlatinum());
        assertEquals(2200.0, investimentoCdb.calcularRendimentoTotal());
    }

}