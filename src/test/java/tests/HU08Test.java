package tests;

import app.getxray.xray.testng.annotations.XrayTest;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.ComplementarSolicitudProyecto;
import pages.Home;
import pages.LoginBizagi;
import pages.NuevoCaso;
import pages.RadicarSolicPc;
import pages.ResultadoRadicacionGestionCodeu;
import utils.BaseTest;
import utils.ConfigReader;

import static utils.Constant.CLIENT_HU08_TC1;
import static utils.Constant.CLIENT_HU08_TC2;
import static utils.Constant.CLIENT_HU08_TC3;
import static utils.Constant.DOCUMENT_TYPE_NIT;

@Listeners({app.getxray.xray.testng.listeners.XrayListener.class})
public class HU08Test extends BaseTest {

    String urlacceso = ConfigReader.get("url_acceso");
    String mail = ConfigReader.get("mail");
    String password = ConfigReader.get("password");

//    Scenario: TC_01 El sistema consulta automáticamente los codeudores existentes en una solicitud
//    Given que una solicitud requiere codeudores y estos estan registrados en PC
//    When se ejecute la integración INT042
//    Then el sistema debe consultar y traer la información de los codeudores
//    And mostrar los datos obtenidos en la solicitud

    @Test
    @XrayTest(key = "CRED-")
    public void caso04ElSistemaDebeCorrerListasRestrictivasTodosLosRelacionadosMiembrosGrupoDeudor() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU08_TC1);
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
        resultadoRadicacionGestionCodeu.abrirPestanaCodeudores();
        Assert.assertTrue(resultadoRadicacionGestionCodeu.existeCodeudorUno(),
                "❌ No se encuentra el codeudor 8008008333");
        Assert.assertTrue(resultadoRadicacionGestionCodeu.existeCodeudorDos(),
                "❌ No se encuentra el codeudor 8008008340");
    }

//    Scenario: TC_02 El sistema consulta automáticamente los codeudores que no existen en una solicitud
//    Given que una solicitud requiere codeudores y estos no estan registrados en PC
//    When se ejecute la integración INT042
//    Then el sistema debe consultar los codeudores y al no encontrarlos no mostrara información en la solicitud
//    And no se le ejecutaran las validaciones correspondientes

    @Test
    @XrayTest(key = "CRED-")
    public void caso02() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU08_TC2);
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
        resultadoRadicacionGestionCodeu.abrirPestanaCodeudores();
        Assert.assertTrue(resultadoRadicacionGestionCodeu.verificarQueNoSeConsultaronCodeudores(),
                "❌ Se consultaron codeudores");
    }

//    Scenario: TC_03 Validaciones de riesgo y listas restrictivas sobre codeudores
//    Given que la solicitud cuenta con codeudor y debe cumplir ciertas validaciones
//    When se incluya en la solicitud
//    Then el sistema debe ejecutar automáticamente las validaciones de riesgo

    @Test
    @XrayTest(key = "CRED-")
    public void caso03() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU08_TC3);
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
        resultadoRadicacionGestionCodeu.abrirPestanaCodeudores();
        Assert.assertTrue(resultadoRadicacionGestionCodeu.verificarValidacionesCodeudores(),
                "❌ No se generaron validaciones a codeudores");
    }

}
