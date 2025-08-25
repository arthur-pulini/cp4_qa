// Arthur Eduardo Luna Pulini - RM 554848
package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ApdexTest {

    private Apdex apdex;

    @BeforeAll
    public static void initGeral(){
        System.out.println("Iniciando: ");
    }

    @BeforeEach
    public void inicializacao(){
        apdex = new Apdex();
    }

    @Test
    public void calcApdex(){
        double score = apdex.calculoApdex(499363, 0, 554848);
        Assertions.assertEquals(0.9, score, 0.001);
    }

    @Test
    public void validarApdexExcelente(){
        double score = apdex.calculoApdex(521557, 0, 554848);
        Assertions.assertEquals(0.94, score, 0.001);
    }

    @Test
    public void validarApdexBom(){
        double score = apdex.calculoApdex(471620, 0, 554848);
        Assertions.assertEquals(0.85, score, 0.001);
    }

    @Test
    public void validarApdexRazoavel(){
        double score = apdex.calculoApdex(388393, 0, 554848);
        Assertions.assertEquals(0.70, score, 0.001);
    }

    @Test
    public void validarApdexRuim(){
        double score = apdex.calculoApdex(277424, 0, 554848);
        Assertions.assertEquals(0.5, score, 0.001);
    }

    @Test
    public void validarApdexInaceitavel(){
        double score = apdex.calculoApdex(0, 0, 554848);
        Assertions.assertEquals(0, score, 0.001);
    }
}
