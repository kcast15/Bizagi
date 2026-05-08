package tests;

import app.getxray.xray.testng.annotations.XrayTest;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.ComplementarSolicitudProyecto;
import pages.Home;
import pages.LoginBizagi;
import pages.NuevoCaso;
import utils.BaseTest;
import utils.ConfigReader;

import static utils.Constant.BADCRM_CLIENT_DOCUMENT;
import static utils.Constant.BLOQPC_DOCUMENT_801801801;
import static utils.Constant.DOCUMENT_TYPE_NIT;

@Listeners({app.getxray.xray.testng.listeners.XrayListener.class})
public class HU03Test extends BaseTest {

    String urlacceso = ConfigReader.get("url_acceso");
    String mail = ConfigReader.get("mail");
    String password = ConfigReader.get("password");

//    Scenario: TC_01 Bloqueo de creación de solicitud para cliente con restricción en CRM
//    Given que un usuario intenta radicar un nuevo proyecto crediticio
//    When el sistema detecta que el cliente cuenta con un bloqueo en CRM
//    Then el sistema debe impedir la creación de la solicitud
//    And mostrar un mensaje al usuario indicando el bloqueo

    @Test
    @XrayTest(key = "CRED-6668")
    public void caso01BloqueoDeCreacionDeSolicitudParaClienteConRestriccionEnCrm() {

        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, BADCRM_CLIENT_DOCUMENT);
        Assert.assertTrue(nuevoCaso.validacionMsgBloq(), "❌ No aparece como cliente bloqueado en CRM.");
    }

//    Scenario: TC_02 Cliente con bloqueo en PC puede continuar con la radicación
//    Given que un usuario intenta radicar un nuevo proyecto crediticio
//    When el sistema detecta que el cliente cuenta con un bloqueo únicamente en PC
//    Then el sistema debe informar en pantalla dicho bloqueo
//    And permitir que el usuario continúe con el proceso de radicación

    @Test
    @XrayTest(key = "CRED-6669")
    public void caso02ClienteConBloqueoEnPcPuedeContinuarLaRadicacion() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, BLOQPC_DOCUMENT_801801801);
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        complementarSolicitudProyecto.abrirTabinfoFirme();
        Assert.assertTrue(nuevoCaso.validacionMsgBloqPC(), "❌ No aparece como cliente bloqueado en PC.");
    }
}
