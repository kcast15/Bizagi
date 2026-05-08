package tests;

import app.getxray.xray.testng.annotations.XrayTest;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.Home;
import pages.LoginBizagi;
import pages.NuevoCaso;
import utils.BaseTest;
import utils.ConfigReader;


import static utils.Constant.CLIENT_HU04_TC1;
import static utils.Constant.DOCUMENT_TYPE_NIT;


@Listeners({app.getxray.xray.testng.listeners.XrayListener.class})
public class HU04Test extends BaseTest {

    String urlacceso = ConfigReader.get("url_acceso");
    String mail = ConfigReader.get("mail");
    String password = ConfigReader.get("password");


    @Test
    public void crearCondicion() {

        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU04_TC1);
        Assert.assertTrue(nuevoCaso.validacionCreacionOk(), "❌ No se creo la solicicitud correctamente.");
    }

//    Scenario: TC_01 Impedir creación de una nueva solicitud cuando ya existe una en curso
//    Given que un usuario intenta radicar un nuevo proyecto crediticio
//    When el sistema detecte que ya existe una solicitud en curso para el mismo cliente
//    Then el sistema debe impedir la creación de una nueva solicitud
//    And mostrar un mensaje indicando que ya existe una solicitud en curso

    @Test(dependsOnMethods = {"crearCondicion"})
    @XrayTest(key = "CRED-6670")
    public void caso01ImpedirCreacionDeUnaNuevaSolicitudCuandoYaExisteUnaEnCurso() {

        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU04_TC1);
        nuevoCaso.darClikSiguiente();
        Assert.assertTrue(nuevoCaso.msgInformarCancelaSolicitudCurso(), "❌ Permite crear solicicitud al encontrar solicitudes en curso.");
    }

//    Scenario: TC_02 notificar en pantalla al gestor comercial si el cliente ya tiene una solicitud en curso
//    Given que un gestor comercial intenta radicar una solicitud
//    When ya exista una solicitud en curso para el mismo cliente
//    Then el sistema debe notificar al gestor comercial con la información de la solicitud en curso

    @Test(dependsOnMethods = {"caso01ImpedirCreacionDeUnaNuevaSolicitudCuandoYaExisteUnaEnCurso"})
    @XrayTest(key = "CRED-6671")
    public void caso02NotificarEnPantallaAlGestorComercialSiElClienteYaTieneUnaSolicitudEnCurso() {

        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU04_TC1);
        Assert.assertTrue(nuevoCaso.msgInformarSolicitudCurso(), "❌ No aparece notificacion de solicitud en curso.");
    }


}
