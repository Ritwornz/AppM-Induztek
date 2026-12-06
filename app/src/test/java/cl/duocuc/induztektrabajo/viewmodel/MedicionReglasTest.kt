package cl.duocuc.induztektrabajo.viewmodel

import cl.duocuc.induztektrabajo.model.calcularIP
import cl.duocuc.induztektrabajo.model.calcularErrorTtr
import cl.duocuc.induztektrabajo.model.ResultadoPrueba
import cl.duocuc.induztektrabajo.model.validarRegistro
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class MedicionReglasTest {


    @Test
    fun ipEsDiezMinutosSobreUnMinuto() {

        val resultado = calcularIP(400.0, 1000.0)!!

        assertEquals(2.5, resultado, 0.0001)
    }


    @Test
    fun noPermiteValoresVacios() {
        val error = validarRegistro("", "20", ResultadoPrueba.APROBADA, "")

        assertNotNull(error)
    }
}
