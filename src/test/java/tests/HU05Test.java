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


import static utils.Constant.CLIENT_HU05_TC1;
import static utils.Constant.CLIENT_HU05_TC13;
import static utils.Constant.CLIENT_HU05_TC3;
import static utils.Constant.CLIENT_HU05_TC4;
import static utils.Constant.CLIENT_HU05_TC5;
import static utils.Constant.CLIENT_HU05_TC6;
import static utils.Constant.CLIENT_HU05_TC7;
import static utils.Constant.CLIENT_HU05_TC8;
import static utils.Constant.CLIENT_HU05_TC9;
import static utils.Constant.DOCUMENT_TYPE_NIT;
import static utils.Constant.SUCC_CLIENT_DOCUMENT;


@Listeners({app.getxray.xray.testng.listeners.XrayListener.class})
public class HU05Test extends BaseTest {

    String urlacceso = ConfigReader.get("url_acceso");
    String mail = ConfigReader.get("mail");
    String password = ConfigReader.get("password");

//    Scenario: TC_01 Usuario selecciona la opción "Desistir"
//    Given que un usuario desea desistir de una solicitud desde la pantalla Complementar Solicitud Proyecto
//    When seleccione la opción "Desistir"
//    Then el sistema debe desplegar un campo obligatorio para registrar el detalle de la causal del desistimiento
//    And el campo de observaciones debe ser obligatorio para desistir la solicitud con éxito

    @Test
    @XrayTest(key = "CRED-")
    public void caso01UsuarioSeleccionaLaOpcionDesistir() {

        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU05_TC1);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        complementarSolicitudProyecto.desistirSolicitud();
        Assert.assertTrue(complementarSolicitudProyecto.validaCampoDetalleCausal(),
                "❌ No se encuentra el campo desplegable Detalle Causal");
    }

//    Scenario: TC_03 Consultar información detallada del cliente
//    Given que el usuario necesita re-ejecutar la información detallada del cliente desde la pantalla Complementar Solicitud Proyecto
//    When seleccione la opción "Consultar información detallada"
//    Then el sistema debe ejecutar las integraciones INT009, INT008, INT040, INT008
//    And mostrar la información actualizada

    @Test
    @XrayTest(key = "CRED-")
    public void caso03ConsultarInformacionDetalladaDelCliente() {

        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU05_TC3);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        complementarSolicitudProyecto.accionSeguirDetallada("5", "2023", "2023", "Se vuelve a consultar detallada");
        Assert.assertTrue(complementarSolicitudProyecto.verificarReEjecucionDetallada(),
                "❌ No se consulto nuevamente detallada");
    }

//    Scenario: TC_04 Consultar información básica de miembros del grupo
//    Given que el usuario necesita re-ejecutar la información básica de los miembros del grupo desde la pantalla Complementar Solicitud Proyecto
//    When seleccione la opción "Consultar información básica miembros grupos"
//    Then el sistema debe ejecutar la integración INT008
//    And mostrar los datos actualizados

    @Test
    @XrayTest(key = "CRED-")
    public void caso04ConsultarInformacionBasicaDeMiembrosDelGrupo() {

        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU05_TC4);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        complementarSolicitudProyecto.accionSeguirBasica("5", "2023", "2023", "Se vuelve a consultar basica");
        Assert.assertTrue(complementarSolicitudProyecto.verificarReEjecucionBasica(), "❌ No se consulto nuevamente basica");
    }

//    Scenario: TC_05 Mostrar modal con información de cadena de valor
//    Given que un usuario se encuentra en la pantalla "Complementar Solicitud Proyecto"
//    When seleccione "Aplica cadena de valor" en la solicitud
//    Then el sistema debe desplegar un modal con la información requerida para diligenciar

    @Test
    @XrayTest(key = "CRED-")
    public void caso05MostrarModalConInformacionDeCadenaDeValor() {

        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU05_TC5);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        complementarSolicitudProyecto.camposCadenaValor();
        Assert.assertTrue(complementarSolicitudProyecto.verificarModalCadena(),
                "❌ No se desplego el campo cadena de valor");
    }

//    Scenario: TC_06 Mostrar lista desplegable de Banca que atiende
//    Given que un usuario se encuentra en la pantalla "Complementar Solicitud Proyecto"
//    When ubique el campo "Banca que atiende" y lo seleccione
//    Then el sistema debe desplegar una lista paramétrica para que el usuario pueda seleccionar una opción

    @Test
    @XrayTest(key = "CRED-")
    public void caso06MostrarListaDesplegableDeBancaQueAtiende() {

        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU05_TC6);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        Assert.assertTrue(complementarSolicitudProyecto.verificarBancaAtiende(),
                "❌ No se encuentra lista desplegable Banca que atiende");
    }

//    Scenario: TC_07 Usuario selecciona un dueño de negocio
//    Given que un usuario se encuentra en la pantalla "Complementar Solicitud Proyecto"
//    When ubique la sección "Dueño de negocio" y se encuentren varios dueños de negocio
//    Then el sistema debe permitir la selección de un único dueño de negocio

    @Test
    @XrayTest(key = "CRED-")
    public void caso07UsuarioSeleccionaUnDuenoDeNegocio() {

        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU05_TC7);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        complementarSolicitudProyecto.informacionAdicional("5", "2023", "2023");
        complementarSolicitudProyecto.seleccionarDuenoNegocio();
        Assert.assertTrue(complementarSolicitudProyecto.verificarSeleccionDueno(),
                "❌ se puede seleccionar mas de un dueno de negocio");
    }

//    Scenario: TC_08 Organización de relacionados por tipo de relación
//    Given que un usuario se encuentra en la pantalla "Complementar Solicitud Proyecto"
//    When ubique la pestaña "Relacionados"
//    Then el sistema debe organizar los relacionados por tipo de relación

    @Test
    @XrayTest(key = "CRED-")
    public void caso08OrganizacionDeRelacionadosPorTipoDeRelacion() {

        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU05_TC8);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        complementarSolicitudProyecto.seleccionarRelacionados("5", "2023", "2023", "asdfasf");
        Assert.assertTrue(complementarSolicitudProyecto.verificarSeccionRepresentante(),
                "❌ se puede visualiza la seccion Representantes");
        Assert.assertTrue(complementarSolicitudProyecto.verificarSeccionAccionistas(),
                "❌ se puede visualiza la seccion Accionistas");
        Assert.assertTrue(complementarSolicitudProyecto.verificarSeccionJunta(),
                "❌ se puede visualiza la seccion Junta Directiva");
        Assert.assertTrue(complementarSolicitudProyecto.verificarSeccionOtrosRelacionados(),
                "❌ se puede visualiza la seccion Otros Relacionados");
    }

//    Scenario: TC_09 Usuario agrega otros relacionados de forma manual
//    Given que un usuario se encuentra en la pantalla "Complementar Solicitud Proyecto"
//    When ubique la pestaña "Relacionados" y acceda a la sección "Otros relacionados manual"
//    Then el sistema debe permitir agregar otros relacionados manualmente

    @Test
    @XrayTest(key = "CRED-")
    public void caso09UsuarioAgregaOtrosRelacionadosDeFormaManual() {

        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU05_TC9);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        complementarSolicitudProyecto.seleccionarRelacionados("5", "2023", "2023", "asdfasf");
        //complementarSolicitudProyecto.agregarRelacionadoNatural("1234567890", "nombre cedula", "apellido cedula");
        complementarSolicitudProyecto.agregarRelacionadoNatural("1234567587", "nombre cedula", "apellido cedula");
        Assert.assertTrue(complementarSolicitudProyecto.verificarRelacionadoUno(),
                "❌ No se creo correctamente el otro relacionado natural");
        complementarSolicitudProyecto.agregarRelacionadoJuridico("803804805", "nombre juridico");
        Assert.assertTrue(complementarSolicitudProyecto.verificarRelacionadoUno(),
                "❌ No se creo correctamente el otro relacionado juridico");
    }

//    Scenario: TC_10 No mostrar check "Solicitar revisión grupo económico" para solicitudes de tipo Nueva o Renovación
//    Given que un usuario crea una solicitud de tipo Nueva o Renovación
//    When ubique la pestaña "Grupo económico"
//    Then el sistema no debe mostrar el check de "Solicitar revisión grupo económico"

    @Test
    @XrayTest(key = "CRED-")
    public void casoDePrueba10() {
// pendiente revisar el metodo seleccionarRevisionGrupo ya que se modifico para el caso de prueba 13
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, SUCC_CLIENT_DOCUMENT);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        complementarSolicitudProyecto.seleccionarRevisionGrupo("5", "2023", "2023", "asdfasf");
        Assert.assertFalse(complementarSolicitudProyecto.verificarRevisionGrupoEconomicoSi(),
                "El mensaje si esta presente");
    }

//    Scenario: TC_11 Sección "Miembros iniciales" no editable en solicitudes específicas
//    Given que un usuario crea una solicitud de un cliente que pertenece a un grupo económico y no es de tipo Nueva o Renovación
//    When ubique la pestaña "Grupo económico"
//    Then el sistema debe mostrar la sección "Miembros iniciales"
//    And la sección no debe ser editable

//    Scenario: TC_12 Sección "Miembros propuestos" editable cuando se selecciona "Solicitar revisión grupo económico"
//    Given que un usuario crea una solicitud de un cliente que pertenece a un grupo económico y no es de tipo Nueva o Renovación
//    When ubique la pestaña "Grupo económico" y seleccione el check "Solicitar revisión grupo económico"
//    Then el sistema debe mostrar la sección "Miembros propuestos"
//    And la sección debe ser editable

//    Scenario: TC_13 Mostrar todos los campos requeridos en Información adicional
//    Given que un usuario se encuentra en la pantalla "Complementar Solicitud Proyecto"
//    When acceda a la sección "Información adicional"
//    Then el sistema debe mostrar todos los campos requeridos para completar la sección

    @Test
    @XrayTest(key = "CRED-")
    public void caso13MostrarTodosLosCamposRequeridosEnInformacionAdicional() {

        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        Home home = new Home();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitud(DOCUMENT_TYPE_NIT, CLIENT_HU05_TC13);
        nuevoCaso.darClikSiguiente();
        ComplementarSolicitudProyecto complementarSolicitudProyecto = new ComplementarSolicitudProyecto();
        complementarSolicitudProyecto.seleccionarRevisionGrupo("5", "2023", "2023", "asdfasf");
        Assert.assertTrue(complementarSolicitudProyecto.verificarRevisionGrupoEconomicoNo(),
                "Alguno de los campos no se encuentra en la pantalla");
    }

}
