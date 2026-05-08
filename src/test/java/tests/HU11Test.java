package tests;

import app.getxray.xray.testng.annotations.XrayTest;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.ComplementarSolicitudProyecto;
import pages.DigitalizarDocumentos;
import pages.Home;
import pages.LoginBizagi;
import pages.NuevoCaso;
import pages.RadicarSolicPc;
import pages.ResultadoRadicacionGestionCodeu;
import utils.BaseTest;
import utils.ConfigReader;


import static utils.Constant.CLIENT_HU11_TC1;
import static utils.Constant.CLIENT_HU11_TC2;
import static utils.Constant.CLIENT_HU11_TC3;
import static utils.Constant.CLIENT_HU11_TC4;
import static utils.Constant.DOCUMENT_TYPE_CC;
import static utils.Constant.DOCUMENT_TYPE_NIT;

@Listeners({app.getxray.xray.testng.listeners.XrayListener.class})
public class HU11Test extends BaseTest {

    String urlacceso = ConfigReader.get("url_acceso");
    String mail = ConfigReader.get("mail");
    String password = ConfigReader.get("password");


//    Scenario: TC_01 El sistema muestra los documentos requeridos para la solicitud
//    Given que una solicitud requiere documentos
//    When se ejecuten las integraciones INT004 y INT035
//    Then el sistema debe mostrar en pantalla los documentos que se requieren
//    And diferenciar entre documentos del deudor y de los codeudores

    @Test
    @XrayTest(key = "CRED-")
    public void caso01() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_CC, CLIENT_HU11_TC1);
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
        Assert.assertTrue(digitalizarDocumentos.verificarSeccionDocumentosCodeudor(), "❌ No se encuentra la sección Documentos Codeudor");
    }

//    Scenario: TC_02 Usuario accede al indexador documental desde la pantalla de digitalización
//    Given que nos encontramos en la pantalla de 'Digitalizar Documentos'
//    When damos clic en el enlace hacia el indexador documental
//    Then el sistema nos deberá direccionar a la aplicación indexador documental
//    And permitir el cargue de documentos

    @Test
    @XrayTest(key = "CRED-")
    public void caso02() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU11_TC2);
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
        digitalizarDocumentos.abrirModuloGestionDocumental();
        BaseTest.cambiarAFocoNuevaPestana(getDriver());
        Assert.assertTrue(digitalizarDocumentos.verificarPantallaModuloGestionDocuental(),
                "❌ No se encuentra la pantalla del Módulo de Gestión Documental");
    }

//    Scenario: TC_03 Verificación automática de documentos cargados
//    Given que el sistema debe validar los documentos cargados
//    When se ejecuten las integraciones INT004 y INT035
//    Then el sistema debe verificar que los documentos requeridos estén completos
//    And mostrar el estado de validación de cada documento

    @Test
    @XrayTest(key = "CRED-")
    public void caso03() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU11_TC3);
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
        digitalizarDocumentos.abrirModuloGestionDocumental();
        BaseTest.cambiarAFocoNuevaPestana(getDriver());
        Assert.assertTrue(digitalizarDocumentos.verificarPantallaModuloGestionDocuental(),
                "❌ No se encuentra la pantalla del Módulo de Gestión Documental");
        Assert.assertTrue(digitalizarDocumentos.verificarListaDeChequeoOk(),
                "❌ No se encuentra la lista de chequeo de documentos OK");
    }

//    Scenario: TC_04 El sistema solicita los documentos faltantes antes de finalizar la digitalización
//    Given que un usuario intenta finalizar la digitalización
//    When falten documentos obligatorios
//    Then el sistema debe solicitar nuevamente el cargue de los documentos faltantes
//    And no permitirá avanzar la solicitud

    @Test
    @XrayTest(key = "CRED-")
    public void caso04() throws InterruptedException {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_CC, CLIENT_HU11_TC4);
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
        Thread.sleep(2000);
        Assert.assertTrue(digitalizarDocumentos.verificarPantallaDigitalizarDoc(),
                "❌ No se encuentren la pantalla de Digitalizar Documentos");
    }
}
