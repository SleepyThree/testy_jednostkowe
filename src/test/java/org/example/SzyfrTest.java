package org.example;

import org.junit.jupiter.api.Assertions;

import static org.junit.jupiter.api.Assertions.*;

class SzyfrTest {

    @org.junit.jupiter.api.Test
    void szyfrujPrzestawieniowoJezeliPusteSlowo() {
        Assertions.assertEquals("", Szyfr.szyfrujPrzestawieniowo(""));

    }

    @org.junit.jupiter.api.Test
    void szyfrujPrzestawieniowoParzystaDlugscSlowa() {
        Assertions.assertEquals("dama", Szyfr.szyfrujPrzestawieniowo("adam"));
    }

    @org.junit.jupiter.api.Test
    void szyfrujPrzestawieniowoJednaLitera() {
        Assertions.assertEquals("x", Szyfr.szyfrujPrzestawieniowo("x"));
    }
    @org.junit.jupiter.api.Test
    void szyfrujPrzestawieniowoNieparzystaDlugos() {
        Assertions.assertEquals("odemk", Szyfr.szyfrujPrzestawieniowo("domek"));
    }
}