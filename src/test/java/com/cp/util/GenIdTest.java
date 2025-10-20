package com.cp.util;

// import net.datafaker.providers.base.App; // Removido, pois não é mais usado
import org.junit.jupiter.api.DisplayName;


import static org.junit.jupiter.api.Assertions.*;



class GenIdTest {



    @org.junit.jupiter.api.BeforeEach
    void setUp() {
    }

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
    }

    @org.junit.jupiter.api.AfterAll
    static void fin() {
        AppLog.getInstance().info("Final do teste em GenIdTest");
    }

    @DisplayName("Teste de geração de ID primo")
    @org.junit.jupiter.api.Test
    void generatePrimeIdTest() {
        GenId geid = new GenId();
        assertTrue(GenId.isPrime(geid.generatePrimeId()));
        assertTrue(GenId.isPrime(geid.generatePrimeId()));
        assertTrue(GenId.isPrime(geid.generatePrimeId()));
        assertTrue(GenId.isPrime(geid.generatePrimeId()));
        assertFalse(GenId.isPrime(4));
        assertFalse(GenId.isPrime(26));
        assertFalse(GenId.isPrime(150));

        AppLog.getInstance().info("Fim do teste em generatePrimeIdTest");

    }


}
