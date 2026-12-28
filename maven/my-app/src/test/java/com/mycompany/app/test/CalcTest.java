package com.mycompany.app;

import org.junit.jupiter.api.Test;

public class CalcTest {

    @Test
    void testCalc()
    {
        Calc calc = new Calc();
        int actualResult = calc.divide(10,5);
        int expectedResult=2;
    }
}
