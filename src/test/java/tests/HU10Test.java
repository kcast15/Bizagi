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


import static utils.Constant.CLIENT_HU10_TC2;
import static utils.Constant.CLIENT_HU10_TC3;
import static utils.Constant.CLIENT_HU10_TC4;
import static utils.Constant.CLIENT_HU10_TC5;
import static utils.Constant.CLIENT_HU10_TC6;
import static utils.Constant.CLIENT_HU10_TC7;
import static utils.Constant.DOCUMENT_TYPE_NIT;
import static utils.Constant.SUCC_CLIENT_DOCUMENT;

@Listeners({app.getxray.xray.testng.listeners.XrayListener.class})
public class HU10Test extends BaseTest {

    String urlacceso = ConfigReader.get("url_acceso");
    String mail = ConfigReader.get("mail");
    String password = ConfigReader.get("password");

//    Scenario: TC_01 El sistema debe correr políticas internas a los codeudores y deudor
//    Given que se inicia una solicitud
//    When se llega a la integración de políticas internas
//    Then el sistema deberá correr este servicio a los codeudores y deudor de la solicitud hasta este momento

    @Test
    @XrayTest(key = "CRED-")
    public void caso01() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, SUCC_CLIENT_DOCUMENT);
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
        digitalizarDocumentos.avanzarSolicitud();
        VerResultadoRadicacion verResultadoRadicacion = new VerResultadoRadicacion();
        Assert.assertTrue(verResultadoRadicacion.verificarPantallaResultadoRadicacion(),
                "❌ No se encuentra la pantalla Ver Resultado Radicación");
        verResultadoRadicacion.verConsultaGrafica();
        Assert.assertTrue(verResultadoRadicacion.verificarParticipantesConsultadosEnPoliticas(),
                "❌ No se encuentra la validación de participantes consultados en políticas internas");
    }

//    Scenario: TC_02 El sistema desiste automáticamente la solicitud por inconsistencia no subsanable
//    Given que una solicitud tiene algún codeudor o deudor en políticas internas
//    When la inconsistencia sea no subsanable
//    Then el sistema debe desistir la solicitud automáticamente

    @Test
    @XrayTest(key = "CRED-")
    public void caso02() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU10_TC2);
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
        digitalizarDocumentos.avanzarSolicitud();
        VerResultadoRadicacion verResultadoRadicacion = new VerResultadoRadicacion();
        Assert.assertTrue(verResultadoRadicacion.verificarPantallaDesistimientoPoliticasNoSubsanables(),
                "❌ No se desistió la solicitud por inconsistencia no subsanable");
    }

//    Scenario: TC_03 Usuario desiste de la solicitud desde la pantalla de validaciones automáticas
//    Given que una solicitud se encuentra en revisión en la pantalla 'Ver Resultado Validaciones Automáticas'
//    When el usuario seleccione "Desistir"
//    Then el sistema debe cancelar la solicitud

    @Test
    @XrayTest(key = "CRED-")
    public void caso03() throws InterruptedException {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU10_TC3);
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
        digitalizarDocumentos.avanzarSolicitud();
        InformacionGlobal infoGlobal = new InformacionGlobal();
        Assert.assertTrue(infoGlobal.verificarPantallaInformacionGlobal(),
                "❌ No se encuentra la pantalla Información Global");
        String numeroPc = infoGlobal.obtenerNumeroPc();
        BizagiExcepcionService bizagi = new BizagiExcepcionService();
        Thread.sleep(6000);
        bizagi.avanzarExcepcionConNumeroPc(numeroPc, JsonUtils.TipoExcepcion.GESTION_AUTOMATIC);
        VerResultadoValidacionesAutom verResultadoValidacionesAutom = new VerResultadoValidacionesAutom();
        verResultadoValidacionesAutom.irInbox();
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaResultadoValidacionesAut(),
                "❌ No se encuentra la pantalla Ver Resultado Validaciones Automáticas");
        verResultadoValidacionesAutom.desistirSolicitud("Se desiste solicitud desde pantalla Ver Resultado Validaciones Automáticas");
        Assert.assertTrue(verResultadoValidacionesAutom.verificarDesistimientoSolicitud(),
                "❌ No se desistió la solicitud desde pantalla Ver Resultado Validaciones Automáticas");
    }

//    Scenario: TC_04 La solicitud continúa cuando la validación automática es favorable
//    Given que una inconsistencia subsanable entra a gestión de excepciones automáticas
//    When la validación es favorable
//    Then el sistema debe permitir que la solicitud continúe

    @Test
    @XrayTest(key = "CRED-")
    public void caso04() throws InterruptedException {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU10_TC4);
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
        digitalizarDocumentos.avanzarSolicitud();
        InformacionGlobal infoGlobal = new InformacionGlobal();
        String numeroPc = infoGlobal.obtenerNumeroPc();
        BizagiExcepcionService bizagi = new BizagiExcepcionService();
        Thread.sleep(6000);
        bizagi.avanzarExcepcionConNumeroPc(numeroPc, JsonUtils.TipoExcepcion.GESTION_AUTOMATIC);
        VerResultadoValidacionesAutom verResultadoValidacionesAutom = new VerResultadoValidacionesAutom();
        verResultadoValidacionesAutom.irInbox();
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaResultadoValidacionesAut(),
                "❌ No se encuentra la pantalla Ver Resultado Validaciones Automáticas");
        verResultadoValidacionesAutom.continuarSolicitud("Se continua solicitud desde pantalla Ver Resultado Validaciones Automáticas");
        VerResultadoRadicacion verResultadoRadicacion = new VerResultadoRadicacion();
        Assert.assertTrue(verResultadoRadicacion.verificarPantallaResultadoRadicacion(),
                "❌ No se encuentra la pantalla Ver Resultado Radicación");
    }

//    Scenario: TC_05 El sistema desiste la solicitud tras una validación manual desfavorable
//    Given que una inconsistencia subsanable entra a gestión de excepciones manuales
//    When la decisión final sea desfavorable
//    Then el sistema debe desistir la solicitud

    @Test
    @XrayTest(key = "CRED-")
    public void caso05() throws InterruptedException {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU10_TC5);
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
        digitalizarDocumentos.avanzarSolicitud();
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
        Assert.assertTrue(verResultadoValidacionesAutom.verificarDesistimientoSolicitud(),
                "❌ No se desistió la solicitud desde pantalla Revisar Excepciones No Autorizadas");
    }

//    Scenario: TC_06 La solicitud continúa cuando la validación manual es favorable
//    Given que una inconsistencia subsanable entra a gestión de excepciones manuales
//    When la decisión final sea favorable
//    Then el sistema debe permitir que la solicitud continúe

    @Test
    @XrayTest(key = "CRED-")
    public void caso06() throws InterruptedException {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU10_TC6);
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
        digitalizarDocumentos.avanzarSolicitud();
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
        VerResultadoRadicacion verResultadoRadicacion = new VerResultadoRadicacion();
        Assert.assertTrue(verResultadoRadicacion.verificarPantallaResultadoRadicacion(),
                "❌ No se encuentra la pantalla Ver Resultado Radicación");
    }

//    Scenario: TC_07 El sistema escala la solicitud a los niveles de aprobación correspondientes
//    Given que una inconsistencia subsanable entra a gestión de excepciones manuales
//    When tiene niveles de aprobación
//    Then el sistema debe escalar la solicitud a los niveles correspondientes para aprobación
//    And notificar a los responsables sobre la solicitud pendiente de aprobación

    @Test
    @XrayTest(key = "CRED-")
    public void caso07() throws InterruptedException {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU10_TC7);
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
        digitalizarDocumentos.avanzarSolicitud();
        InformacionGlobal infoGlobal = new InformacionGlobal();
        String numeroPc = infoGlobal.obtenerNumeroPc();
        BizagiExcepcionService bizagi = new BizagiExcepcionService();
        Thread.sleep(6000);
        bizagi.avanzarExcepcionConNumeroPc(numeroPc, JsonUtils.TipoExcepcion.GESTION_MANUAL_DOS_APROBADORES);
        VerResultadoValidacionesAutom verResultadoValidacionesAutom = new VerResultadoValidacionesAutom();
        verResultadoValidacionesAutom.irInbox();
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaResultadoValidacionesAut(),
                "❌ No se encuentra la pantalla Ver Resultado Validaciones Automáticas");
        verResultadoValidacionesAutom.continuarSolicitud("Se continua solicitud desde pantalla Ver Resultado Validaciones Automáticas");
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaRegistrarResultadoExc(),
                "❌ No se encuentra la pantalla Registrar Resultado Excepción Solicitada");
        verResultadoValidacionesAutom.autorizarSolicitud("Se autoriza la excepcion");
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaRegistrarResultadoExc(),
                "❌ No se encuentra la pantalla Registrar Resultado Excepción Solicitada");
        Thread.sleep(2000);
        verResultadoValidacionesAutom.autorizarSolicitud("Se autoriza la excepcion");
        VerResultadoRadicacion verResultadoRadicacion = new VerResultadoRadicacion();
        Assert.assertTrue(verResultadoRadicacion.verificarPantallaResultadoRadicacion(),
                "❌ No se encuentra la pantalla Ver Resultado Radicación");
    }
}
