package tests;

import app.getxray.xray.testng.annotations.XrayTest;
import integration.BizagiExcepcionService;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.ComplementarSolicitudProyecto;
import pages.ConsultaGrafica;
import pages.Home;
import pages.InformacionGlobal;
import pages.LoginBizagi;
import pages.NuevoCaso;
import pages.RadicarSolicPc;
import pages.VerResultadoValidacionesAutom;
import utils.BaseTest;
import utils.ConfigReader;
import utils.JsonUtils;

import static utils.Constant.CLIENT_HU07_TC1;
import static utils.Constant.CLIENT_HU07_TC2;
import static utils.Constant.CLIENT_HU07_TC3;
import static utils.Constant.CLIENT_HU07_TC4;
import static utils.Constant.CLIENT_HU07_TC5;
import static utils.Constant.CLIENT_HU07_TC6;
import static utils.Constant.CLIENT_HU07_TC7;
import static utils.Constant.DOCUMENT_TYPE_NIT;


@Listeners({app.getxray.xray.testng.listeners.XrayListener.class})
public class HU07Test extends BaseTest {

    String urlacceso = ConfigReader.get("url_acceso");
    String mail = ConfigReader.get("mail");
    String password = ConfigReader.get("password");

//    Scenario: TC_01 El sistema debe correr listas restrictivas a todos los relacionados, miembros de grupo y deudor
//    Given que se inicia una solicitud
//    When se llega a la integración de listas restrictivas
//    Then el sistema deberá correr este servicio para todos los participante de la solicitud hasta este momento

    @Test
    @XrayTest(key = "CRED-")
    public void caso04ElSistemaDebeCorrerListasRestrictivasTodosLosRelacionadosMiembrosGrupoDeudor() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU07_TC1);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        Assert.assertTrue(complementarSolicitudProyecto.validapantallaComplementarSolicitud(),
                "❌ No se encuentren la pantalla Complementar Solicitud Proyecto");
        complementarSolicitudProyecto.solicitudCaminoFeliz("5", "2023", "2023", "Continuar solicitud");
        RadicarSolicPc radicarSolicPc = new RadicarSolicPc();
        Assert.assertTrue(radicarSolicPc.verificarPantallaRadicarSolicPc(),
                "❌ No se encuentren la pantalla Radicar Solicitud PC");
        complementarSolicitudProyecto.consultaGrafica();
        ConsultaGrafica consultaGrafica = new ConsultaGrafica();
        Assert.assertTrue(consultaGrafica.verificarPantallaConsultaGrafica(),
                "❌ No se encuentren la pantalla Consulta Grafica");
        consultaGrafica.visualizarListaRestrictiva();
        Assert.assertTrue(consultaGrafica.verificarParticipantesConsultadosListas(),
                "❌ No se consultaron en listas los participantes requeridos");
    }

//    Scenario: TC_02 El sistema desiste automáticamente la solicitud por inconsistencia no subsanable
//    Given que una solicitud tiene un participante en políticas internas
//    When la inconsistencia sea no subsanable
//    Then el sistema debe desistir la solicitud automáticamente

    @Test
    @XrayTest(key = "CRED-")
    public void caso02ElSistemaDesisteAutomaticamenteLaSolicitudPorInconsistenciaNoSubsanable() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU07_TC2);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        Assert.assertTrue(complementarSolicitudProyecto.validapantallaComplementarSolicitud(),
                "❌ No se encuentren la pantalla Complementar Solicitud Proyecto");
        complementarSolicitudProyecto.solicitudCaminoFeliz("5", "2023", "2023", "Continuar solicitud");
        Assert.assertTrue(complementarSolicitudProyecto.validaDesistimientoListasNoSub(),
                "❌ La solicitud no se desistió por inconsistencia no subsanable");
    }

//    Scenario: TC_03 Usuario cancela solicitud desde 'Ver Resultado Validaciones Automáticas'
//    Given que una solicitud se encuentra en revisión en la pantalla 'Ver Resultado Validaciones Automáticas'
//    When el usuario seleccione "Desistir"
//    Then el sistema debe cancelar la solicitud

    @Test
    @XrayTest(key = "CRED-")
    public void caso03() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU07_TC3);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        Assert.assertTrue(complementarSolicitudProyecto.validapantallaComplementarSolicitud(),
                "❌ No se encuentren la pantalla Complementar Solicitud Proyecto");
        complementarSolicitudProyecto.solicitudCaminoFeliz("5", "2023", "2023", "Continuar solicitud");
        InformacionGlobal infoGlobal = new InformacionGlobal();
        String numeroPc = infoGlobal.obtenerNumeroPc();
        BizagiExcepcionService bizagi = new BizagiExcepcionService();
        bizagi.avanzarExcepcionConNumeroPc(numeroPc, JsonUtils.TipoExcepcion.GESTION_AUTOMATIC);
        VerResultadoValidacionesAutom verResultadoValidacionesAutom = new VerResultadoValidacionesAutom();
        verResultadoValidacionesAutom.irInbox();
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaResultadoValidacionesAut(),
                "❌ No se encuentra la pantalla Ver Resultado Validaciones Automáticas");
        verResultadoValidacionesAutom.desistirSolicitud("Se desiste solicitud desde pantalla Ver Resultado Validaciones Automáticas");
        Assert.assertTrue(verResultadoValidacionesAutom.verificarDesistimientoSolicitud(),
                "❌ No se desistió la solicitud desde pantalla Ver Resultado Validaciones Automáticas");
    }

//    Scenario: TC_04 Gestión de excepciones automáticas permite continuar la solicitud
//    Given que una inconsistencia subsanable entra a gestión de excepciones automáticas
//    When la validación es favorable
//    Then el sistema debe permitir que la solicitud continúe

    @Test
    @XrayTest(key = "CRED-")
    public void caso04() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU07_TC4);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        Assert.assertTrue(complementarSolicitudProyecto.validapantallaComplementarSolicitud(),
                "❌ No se encuentren la pantalla Complementar Solicitud Proyecto");
        complementarSolicitudProyecto.solicitudCaminoFeliz("5", "2023", "2023", "Continuar solicitud");
        InformacionGlobal infoGlobal = new InformacionGlobal();
        String numeroPc = infoGlobal.obtenerNumeroPc();
        BizagiExcepcionService bizagi = new BizagiExcepcionService();
        bizagi.avanzarExcepcionConNumeroPc(numeroPc, JsonUtils.TipoExcepcion.GESTION_AUTOMATIC);
        VerResultadoValidacionesAutom verResultadoValidacionesAutom = new VerResultadoValidacionesAutom();
        verResultadoValidacionesAutom.irInbox();
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaResultadoValidacionesAut(),
                "❌ No se encuentra la pantalla Ver Resultado Validaciones Automáticas");
        verResultadoValidacionesAutom.continuarSolicitud("Se continua solicitud desde pantalla Ver Resultado Validaciones Automáticas");
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaRadicarSolPc(),
                "❌ La solicitud no continuo de la manera que se esperaba desde la pantalla Ver Resultado Validaciones Automáticas");
    }

//    Scenario: TC_05 El sistema desiste la solicitud por decisión desfavorable en excepciones manuales
//    Given que una inconsistencia subsanable entra a gestión de excepciones manuales
//    When la decisión final sea desfavorable
//    Then el sistema debe desistir la solicitud

    @Test
    @XrayTest(key = "CRED-")
    public void caso05() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU07_TC5);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        Assert.assertTrue(complementarSolicitudProyecto.validapantallaComplementarSolicitud(),
                "❌ No se encuentren la pantalla Complementar Solicitud Proyecto");
        complementarSolicitudProyecto.solicitudCaminoFeliz("5", "2023", "2023", "Continuar solicitud");
        InformacionGlobal infoGlobal = new InformacionGlobal();
        String numeroPc = infoGlobal.obtenerNumeroPc();
        BizagiExcepcionService bizagi = new BizagiExcepcionService();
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

//    Scenario: TC_06 Excepción manual favorable permite continuar la solicitud
//    Given que una inconsistencia subsanable entra a gestión de excepciones manuales
//    When la decisión final sea favorable
//    Then el sistema debe permitir que la solicitud continúe

    @Test
    @XrayTest(key = "CRED-")
    public void caso06() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU07_TC6);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        Assert.assertTrue(complementarSolicitudProyecto.validapantallaComplementarSolicitud(),
                "❌ No se encuentren la pantalla Complementar Solicitud Proyecto");
        complementarSolicitudProyecto.solicitudCaminoFeliz("5", "2023", "2023", "Continuar solicitud");
        InformacionGlobal infoGlobal = new InformacionGlobal();
        String numeroPc = infoGlobal.obtenerNumeroPc();
        BizagiExcepcionService bizagi = new BizagiExcepcionService();
        bizagi.avanzarExcepcionConNumeroPc(numeroPc, JsonUtils.TipoExcepcion.GESTION_MANUAL);
        VerResultadoValidacionesAutom verResultadoValidacionesAutom = new VerResultadoValidacionesAutom();
        verResultadoValidacionesAutom.irInbox();
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaResultadoValidacionesAut(),
                "❌ No se encuentra la pantalla Ver Resultado Validaciones Automáticas");
        verResultadoValidacionesAutom.continuarSolicitud("Se continua solicitud desde pantalla Ver Resultado Validaciones Automáticas");
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaRegistrarResultadoExc(),
                "❌ No se encuentra la pantalla Registrar Resultado Excepción Solicitada");
        verResultadoValidacionesAutom.autorizarSolicitud("Se autoriza la excepcion");
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaRadicarSolPc(),
                "❌ La solicitud no continuo de la manera que se esperaba desde la pantalla Registrar decision");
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
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU07_TC7);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        Assert.assertTrue(complementarSolicitudProyecto.validapantallaComplementarSolicitud(),
                "❌ No se encuentren la pantalla Complementar Solicitud Proyecto");
        complementarSolicitudProyecto.solicitudCaminoFeliz("5", "2023", "2023", "Continuar solicitud");
        InformacionGlobal infoGlobal = new InformacionGlobal();
        String numeroPc = infoGlobal.obtenerNumeroPc();
        BizagiExcepcionService bizagi = new BizagiExcepcionService();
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
        Assert.assertTrue(verResultadoValidacionesAutom.verificarPantallaRadicarSolPc(),
                "❌ La solicitud no continuo de la manera que se esperaba desde la pantalla Registrar decision");
    }


}
