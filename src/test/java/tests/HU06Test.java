package tests;

import app.getxray.xray.testng.annotations.XrayTest;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.LoginBizagi;
import pages.Home;
import pages.NuevoCaso;
import pages.ComplementarSolicitudProyecto;
import pages.AsignarSolicGrupo;
import pages.AnalizarModGrupo;
import pages.AutorizarModGrupo;
import pages.GrabarGrupo;
import pages.InformacionGlobal;
import utils.BaseTest;
import utils.ConfigReader;


import static utils.Constant.CLIENT_HU06_TC1;
import static utils.Constant.CLIENT_HU06_TC2;
import static utils.Constant.CLIENT_HU06_TC3;
import static utils.Constant.DOCUMENT_TYPE_NIT;

@Listeners({app.getxray.xray.testng.listeners.XrayListener.class})
public class HU06Test extends BaseTest {

    String urlacceso = ConfigReader.get("url_acceso");
    String mail = ConfigReader.get("mail");
    String password = ConfigReader.get("password");

//    Scenario: TC_01 Validación del flujo de una solicitud de Grupo Económico
//    Given que se radica una solicitud de Grupo Económico
//    When el sistema la reciba
//    Then debe seguir el flujo correcto de validaciones y aprobación
//    And registrar cada paso en el sistema

    @Test
    @XrayTest(key = "CRED-")
    public void caso01ValidacionDelFlujoDeUnaSolicitudDeGrupoEconomico() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitudGrupo(DOCUMENT_TYPE_NIT, CLIENT_HU06_TC1);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        complementarSolicitudProyecto.solicitudCaminoFelizGrupo("5", "2023", "2023", "Se continua validacion grupo");
        AsignarSolicGrupo asignarSolicGrupo = new AsignarSolicGrupo();
        Assert.assertTrue(asignarSolicGrupo.verificarPantallaAsignarSolic(),
                "❌ No se encuentren la pantalla Asignar solicitud Grupo Economico");
        asignarSolicGrupo.asignarSolicitudUsuario();
        AnalizarModGrupo analizarModGrupo = new AnalizarModGrupo();
        Assert.assertTrue(analizarModGrupo.verificarPantallaAnalizarMod(),
                "❌ No se encuentren la pantalla Analizar modificacion Grupo Economico");
        analizarModGrupo.continuarSolicitud("Modificacion analizada");
        AutorizarModGrupo autorizarModGrupo = new AutorizarModGrupo();
        Assert.assertTrue(autorizarModGrupo.verificarPantallaAutorizarMod(),
                "❌ No se encuentren la pantalla Autorizar modificacion Grupo Economico");
        autorizarModGrupo.continuarSolicitud("Modificacion Autorizada");
        GrabarGrupo grabarGrupo = new GrabarGrupo();
        Assert.assertTrue(grabarGrupo.verificarPantallaGrabarGrupo(),
                "❌ No se encuentren la pantalla Grabar Grupo Economico");
        grabarGrupo.continuarSolicitud("Grupo Grabado");
        InformacionGlobal informacionGlobal = new InformacionGlobal();
        Assert.assertTrue(informacionGlobal.verificarPantallaFinalizarRadicacion(), "❌ No se finalizo la solicitud");
    }

//    Scenario: TC_02 Devolución de solicitud por incumplimiento de requisitos
//    Given que una solicitud de Grupo Económico no cumple con los requisitos
//    When el área de Gestión de Grupo Económico la devuelva
//    Then el sistema debe registrar la devolución
//    And notificar al usuario sobre la devolución y su motivo

    @Test
    @XrayTest(key = "CRED-")
    public void caso02DevolucionDeSolicitudPorIncumplimientoDeRequisitos() throws InterruptedException {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitudGrupo(DOCUMENT_TYPE_NIT, CLIENT_HU06_TC2);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        complementarSolicitudProyecto.solicitudCaminoFelizGrupo("5", "2023", "2023", "Se continua validacion grupo");
        AsignarSolicGrupo asignarSolicGrupo = new AsignarSolicGrupo();
        Assert.assertTrue(asignarSolicGrupo.verificarPantallaAsignarSolic(),
                "❌ No se encuentren la pantalla Asignar solicitud Grupo Economico");
        asignarSolicGrupo.asignarSolicitudUsuario();
        AnalizarModGrupo analizarModGrupo = new AnalizarModGrupo();
        Assert.assertTrue(analizarModGrupo.verificarPantallaAnalizarMod(),
                "❌ No se encuentren la pantalla Analizar modificacion Grupo Economico");
        analizarModGrupo.consultarBasica("Consultar Basica");
        Thread.sleep(3000);
        analizarModGrupo.devolverSolicitud("Se devuelve solicitud");
        Assert.assertTrue(complementarSolicitudProyecto.validapantallaComplementarSolicitud(),
                "❌ No se encuentren la pantalla Complementar Solicitud Proyecto");
    }

//    Scenario: TC_03 Al completar la solicitud, la información debe ser registrada en PC
//    Given que una solicitud de Grupo Económico debe registrarse en el sistema
//    When se complete el proceso
//    Then el verificador de grupo económico debe grabar la información en PC

    @Test
    @XrayTest(key = "CRED-")
    public void caso03AlCompletarLaSolicitudLaInformacionDebeSerRegistradaEnPc() throws InterruptedException {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitudGrupo(DOCUMENT_TYPE_NIT, CLIENT_HU06_TC3);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        complementarSolicitudProyecto.solicitudCaminoFelizGrupo("5", "2023", "2023", "Se continua validacion grupo");
        AsignarSolicGrupo asignarSolicGrupo = new AsignarSolicGrupo();
        Assert.assertTrue(asignarSolicGrupo.verificarPantallaAsignarSolic(),
                "❌ No se encuentren la pantalla Asignar solicitud Grupo Economico");
        asignarSolicGrupo.asignarSolicitudUsuario();
        AnalizarModGrupo analizarModGrupo = new AnalizarModGrupo();
        Assert.assertTrue(analizarModGrupo.verificarPantallaAnalizarMod(),
                "❌ No se encuentren la pantalla Analizar modificacion Grupo Economico");
        analizarModGrupo.continuarSolicitud("Modificacion analizada");
        AutorizarModGrupo autorizarModGrupo = new AutorizarModGrupo();
        Assert.assertTrue(autorizarModGrupo.verificarPantallaAutorizarMod(),
                "❌ No se encuentren la pantalla Autorizar modificacion Grupo Economico");
        autorizarModGrupo.devolverSolicitud("Se devuelve solicitud a Analizar Modificacion de grupo");
        Assert.assertTrue(analizarModGrupo.verificarPantallaAnalizarMod(),
                "❌ No se encuentren la pantalla Analizar modificacion Grupo Economico");
        analizarModGrupo.continuarSolicitud("Se continua modificacion analizada");
        Assert.assertTrue(autorizarModGrupo.verificarPantallaAutorizarMod(),
                "❌ No se encuentren la pantalla Autorizar modificacion Grupo Economico");
        autorizarModGrupo.continuarSolicitud("Se autoriza Modificacion de grupo");
        GrabarGrupo grabarGrupo = new GrabarGrupo();
        Assert.assertTrue(grabarGrupo.verificarPantallaGrabarGrupo(),
                "❌ No se encuentren la pantalla Grabar Grupo Economico");
        grabarGrupo.consultarGrupo("Se consulta Grupo Grabado");
        Thread.sleep(3000);
        grabarGrupo.continuarSolicitud("Grupo Grabado");
        InformacionGlobal informacionGlobal = new InformacionGlobal();
        Assert.assertTrue(informacionGlobal.verificarPantallaFinalizarRadicacion(), "❌ No se finalizo la solicitud");
    }

}
