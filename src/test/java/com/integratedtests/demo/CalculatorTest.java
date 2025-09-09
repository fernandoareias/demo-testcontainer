package com.integratedtests.demo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    @Test
    void calculatorDivisionTest() {
        Calculator calculador = new Calculator();
        Assertions.assertEquals(2, calculador.integerDivision(4, 2));
    }
}
