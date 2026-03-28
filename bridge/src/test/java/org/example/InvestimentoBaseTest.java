package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvestimentoBaseTest {

    @Test
    void deveRetornarRendimentoInvestimentoBaseComContaBase() {
        InvestimentoBase investimentoBase = new InvestimentoBase(1000.0, new ContaBase());
        assertEquals(1000.0, investimentoBase.calcularRendimentoTotal());
    }

    @Test
    void deveRetornarRendimentoInvestimentoBaseComContaPrata() {
        InvestimentoBase investimentoBase = new InvestimentoBase(1000.0, new ContaPrata());
        assertEquals(1000.0, investimentoBase.calcularRendimentoTotal());
    }

    @Test
    void deveRetornarRendimentoInvestimentoBaseComContaOuro() {
        InvestimentoBase investimentoBase = new InvestimentoBase(1000.0, new ContaOuro());
        assertEquals(1000.0, investimentoBase.calcularRendimentoTotal());
    }

    @Test
    void deveRetornarRendimentoInvestimentoBaseComContaPlatinum() {
        InvestimentoBase investimentoBase = new InvestimentoBase(1000.0, new ContaPlatinum());
        assertEquals(1000.0, investimentoBase.calcularRendimentoTotal());
    }

}