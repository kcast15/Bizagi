package tests;

import app.getxray.xray.testng.annotations.XrayTest;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.ComplementarSolicitudProyecto;
import pages.DigitalizarDocumentos;
import pages.Home;
import pages.InformacionGlobal;
import pages.LoginBizagi;
import pages.NuevoCaso;
import pages.RadicarSolicPc;
import pages.ResultadoRadicacionGestionCodeu;
import pages.VerResultadoRadicacion;
import utils.BaseTest;
import utils.ConfigReader;

import static utils.Constant.CLIENT_HU12_TC1;
import static utils.Constant.CLIENT_HU12_TC2;
import static utils.Constant.DOCUMENT_TYPE_NIT;

@Listeners({app.getxray.xray.testng.listeners.XrayListener.class})
public class HU12Test extends BaseTest {

    String urlacceso = ConfigReader.get("url_acceso");
    String mail = ConfigReader.get("mail");
    String password = ConfigReader.get("password");

//    Scenario: TC_01 Usuario debe ingresar el detalle de la causal antes de desistir
//    Given que un usuario está en la pantalla 'Ver Resultado Radicación'
//    When seleccione la opción "Desistir"
//    Then el sistema debe solicitar el detalle de la causal antes de proceder con el desistimiento
//    And validar que el campo de causal sea obligatorio

    @Test
    @XrayTest(key = "CRED-")
    public void caso01() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU12_TC1);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        Assert.assertTrue(complementarSolicitudProyecto.validapantallaComplementarSolicitud(),
                "❌ No se encuentren la pantalla Complementar Solicitud Proyecto");
        complementarSolicitudProyecto.solicitudCaminoFeliz("5", "2023", "2023", "Continuar solicitud");
        RadicarSolicPc radicarSolicPc = new RadicarSolicPc();
        Assert.assertTrue(radicarSolicPc.verificarPantallaRadicarSolicPc(),
                "❌ No se encuentren la pantalla Radicar Solicitud PC");
        radicarSolicPc.caminoFelizRadicarSolicitudPc();
        ResultadoRadicacionGestionCodeu resultadoRadicacionGestionCodeu = new ResultadoRadicacionGestionCodeu();
        Assert.assertTrue(resultadoRadicacionGestionCodeu.verificarPantallaGestionCodeu(),
                "❌ No se encuentren la pantalla Resultado Radicación y Gestión Codeudores");
        resultadoRadicacionGestionCodeu.continuarSolicitud("Se continua solicitud");
        DigitalizarDocumentos digitalizarDocumentos = new DigitalizarDocumentos();
        Assert.assertTrue(digitalizarDocumentos.verificarPantallaDigitalizarDoc(),
                "❌ No se encuentren la pantalla de Digitalizar Documentos");
        Assert.assertTrue(digitalizarDocumentos.verificarSeccionDocumentosDeudor(), "❌ No se encuentra la sección Documentos Deudor");
        digitalizarDocumentos.avanzarSolicitud();
        VerResultadoRadicacion verResultadoRadicacion = new VerResultadoRadicacion();
        verResultadoRadicacion.desistirSolicitud("Se desistió la solicitud");
        InformacionGlobal informacionGlobal = new InformacionGlobal();
        Assert.assertTrue(informacionGlobal.verificarPantallaSolicitudDesistida(),
                "❌ No se desistio la solicitud correctamente");
    }

//    Scenario: TC_02 Usuario re-ejecuta el proceso de gestión de codeudores desde la pantalla 'Ver Resultado Radicación'
//    Given que el usuario necesita gestionar codeudores
//    When seleccione la opción "Gestionar Codeudores"
//    Then el sistema debe re-ejecutar el proceso de Gestión de Codeudores
//    And actualizar la información de los codeudores en la solicitud

    @Test
    @XrayTest(key = "CRED-")
    public void caso02() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU12_TC2);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        Assert.assertTrue(complementarSolicitudProyecto.validapantallaComplementarSolicitud(),
                "❌ No se encuentren la pantalla Complementar Solicitud Proyecto");
        complementarSolicitudProyecto.solicitudCaminoFeliz("5", "2023", "2023", "Continuar solicitud");
        RadicarSolicPc radicarSolicPc = new RadicarSolicPc();
        Assert.assertTrue(radicarSolicPc.verificarPantallaRadicarSolicPc(),
                "❌ No se encuentren la pantalla Radicar Solicitud PC");
        radicarSolicPc.caminoFelizRadicarSolicitudPc();
        ResultadoRadicacionGestionCodeu resultadoRadicacionGestionCodeu = new ResultadoRadicacionGestionCodeu();
        Assert.assertTrue(resultadoRadicacionGestionCodeu.verificarPantallaGestionCodeu(),
                "❌ No se encuentren la pantalla Resultado Radicación y Gestión Codeudores");
        resultadoRadicacionGestionCodeu.continuarSolicitud("Se continua solicitud");
        DigitalizarDocumentos digitalizarDocumentos = new DigitalizarDocumentos();
        Assert.assertTrue(digitalizarDocumentos.verificarPantallaDigitalizarDoc(),
                "❌ No se encuentren la pantalla de Digitalizar Documentos");
        Assert.assertTrue(digitalizarDocumentos.verificarSeccionDocumentosDeudor(), "❌ No se encuentra la sección Documentos Deudor");
        digitalizarDocumentos.avanzarSolicitud();
        VerResultadoRadicacion verResultadoRadicacion = new VerResultadoRadicacion();
        verResultadoRadicacion.gestionarCodeudores("Se Re-ejecuta el proceso de gestión de codeudores");
        Assert.assertTrue(resultadoRadicacionGestionCodeu.verificarPantallaGestionCodeu(),
                "❌ No se re-ejecutó el proceso de gestión de codeudores correctamente");
        resultadoRadicacionGestionCodeu.continuarSolicitud("Se continua solicitud");
        Assert.assertTrue(digitalizarDocumentos.verificarPantallaDigitalizarDocDevueltos(),
                "❌ No se encuentren la pantalla de Digitalizar Documentos");
        digitalizarDocumentos.avanzarSolicitud();
        Assert.assertTrue(verResultadoRadicacion.verificarPantallaResultadoRadicacion(),
                "❌ Se re-ejecutó el proceso de gestión de codeudores correctamente");
    }
}
