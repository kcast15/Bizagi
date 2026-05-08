package tests;

import app.getxray.xray.testng.annotations.XrayTest;
import integration.BizagiExcepcionService;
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
import pages.VerResultadoValidacionesAutom;
import utils.BaseTest;
import utils.ConfigReader;
import utils.JsonUtils;

import static utils.Constant.CLIENT_HU13_TC1;
import static utils.Constant.CLIENT_HU13_TC2;
import static utils.Constant.CLIENT_HU13_TC3;
import static utils.Constant.DOCUMENT_TYPE_NIT;

@Listeners({app.getxray.xray.testng.listeners.XrayListener.class})
public class HU13Test extends BaseTest {

    String urlacceso = ConfigReader.get("url_acceso");
    String mail = ConfigReader.get("mail");
    String password = ConfigReader.get("password");

//    Scenario: TC_01 El sistema solicita VoBo del jefe dueño del negocio aprobado
//    Given que una solicitud requiere visto bueno del jefe dueño del negocio
//    When el sistema detecte esta condición
//    Then debe enviarla al flujo de excepción y se aprueba
//    And la solicitud debe continuar

    @Test
    @XrayTest(key = "CRED-")
    public void caso01() throws InterruptedException {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU13_TC1);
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
        verResultadoRadicacion.continuarSolicitud("Se Continua solicitud");
        InformacionGlobal infoGlobal = new InformacionGlobal();
        String numeroPc = infoGlobal.obtenerNumeroPc();
        BizagiExcepcionService bizagi = new BizagiExcepcionService();
        Thread.sleep(6000);
        bizagi.avanzarExcepcionConNumeroPc(numeroPc, JsonUtils.TipoExcepcion.GESTION_MANUAL);
        VerResultadoValidacionesAutom verResultadoValidacionesAutom = new VerResultadoValidacionesAutom();
        verResultadoValidacionesAutom.irInbox();
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaResultadoValidacionesAut(),
                "❌ No se encuentra la pantalla Ver Resultado Validaciones Automáticas");
        verResultadoValidacionesAutom.continuarSolicitud("Se continua solicitud desde pantalla Ver Resultado Validaciones Automáticas");
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaRegistrarResultadoExc(),
                "❌ No se encuentra la pantalla Registrar Resultado Excepción Solicitada");
        verResultadoValidacionesAutom.autorizarSolicitud("Se autoriza la excepcion");
    }

//    Scenario: TC_02 El sistema solicita VoBo del jefe dueño del negocio negada
//    Given que una solicitud requiere visto bueno del jefe dueño del negocio
//    When el sistema detecte esta condición
//    Then debe enviarla al flujo de excepción y no se aprueba
//    And la solicitud debe desistirse

    @Test
    @XrayTest(key = "CRED-")
    public void caso02() throws InterruptedException {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU13_TC2);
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
        verResultadoRadicacion.continuarSolicitud("Se Continua solicitud");
        InformacionGlobal infoGlobal = new InformacionGlobal();
        String numeroPc = infoGlobal.obtenerNumeroPc();
        BizagiExcepcionService bizagi = new BizagiExcepcionService();
        Thread.sleep(6000);
        bizagi.avanzarExcepcionConNumeroPc(numeroPc, JsonUtils.TipoExcepcion.GESTION_MANUAL);
        VerResultadoValidacionesAutom verResultadoValidacionesAutom = new VerResultadoValidacionesAutom();
        verResultadoValidacionesAutom.irInbox();
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaResultadoValidacionesAut(),
                "❌ No se encuentra la pantalla Ver Resultado Validaciones Automáticas");
        verResultadoValidacionesAutom.continuarSolicitud("Se continua solicitud desde pantalla Ver Resultado Validaciones Automáticas");
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaRegistrarResultadoExc(),
                "❌ No se encuentra la pantalla Registrar Resultado Excepción Solicitada");
        verResultadoValidacionesAutom.noAutorizarSolicitud("Se desistió la solicitud");
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaRevisarExcepcionesNoAutorizadas(),
                "❌ o se encuentra la pantalla Revisar Excepciones No Autorizadas");
        verResultadoValidacionesAutom.desistirSolicitudConDetalle("Se desistió la solicitud desde pantalla Revisar Excepciones No Autorizadas");
        Assert.assertTrue(verResultadoValidacionesAutom.verificarDesistimiento(),
                "❌ No se desistió la solicitud desde pantalla Revisar Excepciones No Autorizadas");
    }

//    Scenario: TC_03 El sistema no requiere VoBo del jefe dueño del negocio
//    Given que una solicitud no requiere visto bueno del dueño del negocio
//    When el sistema detecte esta condición
//    Then debe continuar con normalidad la solicitud

    @Test
    @XrayTest(key = "CRED-")
    public void caso03() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU13_TC3);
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
        verResultadoRadicacion.continuarSolicitud("Se Continua solicitud");
        Assert.assertTrue(verResultadoRadicacion.verificarPantallaVerificarDocumentos(),
                "❌ No se esta en la pantalla de Verificacion Documental");
    }

}
