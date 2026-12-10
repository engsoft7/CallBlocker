package com.example.callblocker.util

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.assertEquals
import org.junit.Test

class PhoneNumberUtilTest {

    @Test
    fun normalize_removeFormatacao() {
        assertEquals("11988887777", PhoneNumberUtil.normalize("(11) 98888-7777"))
        assertEquals("5511988887777", PhoneNumberUtil.normalize("+55 11 98888 7777"))
        assertEquals("1198888777", PhoneNumberUtil.normalize("001198888777"))
        assertEquals("", PhoneNumberUtil.normalize(null))
        assertEquals("", PhoneNumberUtil.normalize("Desconhecido"))
    }

    @Test
    fun matches_mesmoNumeroFormatosDiferentes() {
        assertTrue(PhoneNumberUtil.matches("(11) 98888-7777", "+5511988887777"))
        assertTrue(PhoneNumberUtil.matches("11988887777", "+55 11 98888-7777"))
        assertTrue(PhoneNumberUtil.matches("988887777", "11988887777"))
    }

    @Test
    fun matches_numerosDiferentesNaoCasam() {
        assertFalse(PhoneNumberUtil.matches("11988887777", "11988887778"))
        assertFalse(PhoneNumberUtil.matches("11988887777", "21988887777"))
    }

    @Test
    fun matches_vazioNuncaCasa() {
        assertFalse(PhoneNumberUtil.matches("", "11988887777"))
        assertFalse(PhoneNumberUtil.matches("11988887777", null))
        assertFalse(PhoneNumberUtil.matches("Desconhecido", "11988887777"))
    }

    @Test
    fun matches_sufixoCurtoNaoCasa() {
        // menos de 8 dígitos significativos não deve casar por sufixo
        assertFalse(PhoneNumberUtil.matches("7777", "11988887777"))
        assertFalse(PhoneNumberUtil.matches("8887777", "11988887777"))
    }

    @Test
    fun matchesAny_encontraNaLista() {
        val lista = listOf("(11) 98888-7777", "2140041234")
        assertTrue(PhoneNumberUtil.matchesAny(lista, "+5511988887777"))
        assertFalse(PhoneNumberUtil.matchesAny(lista, "+5531999990000"))
        assertFalse(PhoneNumberUtil.matchesAny(lista, "Desconhecido"))
        assertFalse(PhoneNumberUtil.matchesAny(emptyList(), "11988887777"))
    }
}
