package cl.duocuc.induztektrabajo.viewmodel

// Importamos el validador que contiene las reglas de negocio del login
import cl.duocuc.induztektrabajo.model.LoginValidator
// Funciones de JUnit para asegurar que un resultado sea falso o verdadero
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
// Anotación obligatoria de JUnit 4 para marcar un método como prueba unitaria
import org.junit.Test

class LoginViewModelTest {

    // -------------------------------------------------------------
    // PRUEBA 1: Correo corporativo válido
    // -------------------------------------------------------------
    @Test
    fun validar_correoCorporativoValido_devuelveTrue() {
        val correo = "tecnico@induztek.cl"

        val resultado = LoginValidator.correoEsValido(correo)

        assertTrue(resultado)
    }


    @Test
    fun validar_correoSinArrobaOSinDominio_devuelveFalse() {
        val sinArroba = "tecnicoinduztek.cl"
        val sinPunto = "tecnico@induztek"

        assertFalse(LoginValidator.correoEsValido(sinArroba))
        assertFalse(LoginValidator.correoEsValido(sinPunto))
    }


    @Test
    fun validar_contrasenaMinimaSeisCaracteres_cumpleRegla() {
        val claveValida = "123456"
        val claveCorta = "12345"


        assertTrue(LoginValidator.contrasenaEsValida(claveValida))
        assertFalse(LoginValidator.contrasenaEsValida(claveCorta))
    }
}
