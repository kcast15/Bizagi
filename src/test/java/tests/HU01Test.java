package tests;

import app.getxray.xray.testng.annotations.XrayTest;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.LoginBizagi;
import utils.BaseTest;
import utils.ConfigReader;


@Listeners({app.getxray.xray.testng.listeners.XrayListener.class})
public class HU01Test extends BaseTest {

    //URL de acceso al aplicativo
    String urlacceso = ConfigReader.get("url_acceso");
    String mail = ConfigReader.get("mail");
    String password = ConfigReader.get("password");
    String passwordErrado = ConfigReader.get("password_errado");


//    Scenario: TC_01 Usuario ingresa credenciales correctas
//    Given que un usuario intenta ingresar al sistema
//    When introduce sus credenciales en Azure AD
//    Then el sistema debe validar la autenticación
//    And permitir el acceso si las credenciales son correctas

    @Test
    @XrayTest(key = "CRED-6579")
    public void caso01UsuarioIingresaCredencialesCorrectas() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Assert.assertTrue(login.loginExitoso(), "❌ El login no fue exitoso.");
    }

//    Scenario: TC_02 Usuario ingresa credenciales incorrectas
//    Given que un usuario intenta ingresar al sistema
//    When introduce credenciales incorrectas en Azure AD
//    Then el sistema debe mostrar un mensaje de error de autenticación
//    And no permitir el acceso al sistema

    @Test
    @XrayTest(key = "CRED-6580")
    public void caso02UsuarioIngresaCredencialesIncorrectas() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, passwordErrado);
        Assert.assertTrue(login.loginError(), "❌ El login fue exitoso.");
    }

//    Scenario: TC_03 Usuario inactivo por tiempo prolongado
//    Given que un usuario tiene la sesión abierta
//    When pasa un tiempo determinado sin actividad
//    Then el sistema debe cerrar la sesión automáticamente
//    And redirigir al usuario a la pantalla de inicio de sesión

    @Test
    @XrayTest(key = "CRED-6581")
    public void caso03UsuarioInactivoPorTiempoProlongado() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.inactivitySession(mail, password);
    }

//    Scenario: TC_04 Usuario cierra sesión manualmente
//    Given que un usuario desea cerrar sesión
//    When selecciona la opción de cerrar sesión en el sistema
//    Then el sistema debe terminar la sesión actual
//    And redirigir al usuario a la pantalla de inicio de sesión

    @Test
    @XrayTest(key = "CRED-6582")
    public void caso04UsuarioCierraSesionManualmente() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.closeManual(mail, password);
    }
}
