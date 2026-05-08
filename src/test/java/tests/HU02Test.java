package tests;

import app.getxray.xray.testng.annotations.XrayTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.Home;
import pages.LoginBizagi;
import pages.NuevoCaso;
import utils.BaseTest;
import utils.ConfigReader;


import static utils.Constant.CLIENT_HU02_TC3;
import static utils.Constant.CLIENT_HU02_TC7;
import static utils.Constant.DOCUMENT_TYPE_CC;
import static utils.Constant.DOCUMENT_TYPE_CE;
import static utils.Constant.DOCUMENT_TYPE_ESN;
import static utils.Constant.DOCUMENT_TYPE_NEX;
import static utils.Constant.DOCUMENT_TYPE_NIT;
import static utils.Constant.DOCUMENT_TYPE_PA;
import static utils.Constant.DOCUMENT_TYPE_PS;
import static utils.Constant.DOCUMENT_TYPE_RC;
import static utils.Constant.DOCUMENT_TYPE_RUT;
import static utils.Constant.DOCUMENT_TYPE_TI;


@Listeners({app.getxray.xray.testng.listeners.XrayListener.class})
public class HU02Test extends BaseTest {

    String urlacceso = ConfigReader.get("url_acceso");
    String mail = ConfigReader.get("mail");
    String password = ConfigReader.get("password");

    //Se instancia DataProvider para los tipos de identificación de personas naturales y jurídicas.

    @DataProvider(name = "DatosIdentificacionPN", parallel = true)
    public Object[][] getDatosIdentificacionPN() {
        return new Object[][]{
                {DOCUMENT_TYPE_CC, "7166146"},
                {DOCUMENT_TYPE_CE, "508729"},
                {DOCUMENT_TYPE_TI, "9905011151"},
                {DOCUMENT_TYPE_RC, "35755564"},
                {DOCUMENT_TYPE_PS, "51874123"},
                {DOCUMENT_TYPE_RUT, "625478199"},
        };
    }

    @DataProvider(name = "DatosIdentificacionPJ", parallel = true)
    public Object[][] getDatosIdentificacionPJ() {
        return new Object[][]{
                {DOCUMENT_TYPE_NIT, "800123001"},
                {DOCUMENT_TYPE_PA, "400005121"},
                {DOCUMENT_TYPE_NEX, "7586521038"},
                {DOCUMENT_TYPE_ESN, "329700"},
        };
    }

    @DataProvider(name = "DatosIdentificacionProsPJPN", parallel = true)
    public Object[][] getDatosIdentificacionProsPJPN() {
        return new Object[][]{
                {DOCUMENT_TYPE_CC, "7167176"},
                {DOCUMENT_TYPE_CE, "558779"},
                {DOCUMENT_TYPE_TI, "9965071151"},
                {DOCUMENT_TYPE_RC, "35785764"},
                {DOCUMENT_TYPE_PS, "51834173"},
                {DOCUMENT_TYPE_RUT, "626478799"},
                {DOCUMENT_TYPE_NIT, "800723001"},
                {DOCUMENT_TYPE_PA, "400075121"},
                {DOCUMENT_TYPE_NEX, "7586721038"},
                {DOCUMENT_TYPE_ESN, "329770"},
        };
    }

    //Inicio de casos de prueba

//    Scenario: TC_01 Usuario crea una solicitud para clientes Persona Natural (CC,CE, TI, RC, PS, RUT)
//    Given que un usuario desea crear una solicitud
//    When selecciona el tipo de identificación "Persona Natural"
//    Then el sistema debe permitir la creación de la solicitud
//    And mostrar los campos correspondientes para Persona Natural

    @Test(dataProvider = "DatosIdentificacionPN")
    @XrayTest(key = "CRED-6584")
    public void caso01UsuarioCreaUnaSolicitudParaClientesPersonaNatural(String tipoId, String numeroIdentificacion) {
        getNuevoCaso(tipoId, numeroIdentificacion);
    }

//    Scenario: TC_02 Usuario crea una solicitud para clientes Persona Jurídica (NIT, PA, NEX, ESN)
//    Given que un usuario desea crear una solicitud
//    When selecciona el tipo de identificación "Persona Jurídica"
//    Then el sistema debe habilitar los campos específicos para este tipo de cliente

    @Test(dataProvider = "DatosIdentificacionPJ")
    @XrayTest(key = "CRED-6585")
    public void caso02UsuarioCreaUnaSolicitudParaClientesPersonaJuridica(String tipoId, String numeroIdentificacion) {
        getNuevoCaso(tipoId, numeroIdentificacion);
    }

//    Scenario: TC_05 Usuario crea una solicitud para cliente prospecto juridico o natural
//    Given que un usuario requiere crear una solicitud
//    When ingrese números de identificación de clientes prospecto juridico o natural creados en CRM
//    Then el sistema deberá generar correctamente la solicitud

    @Test(dataProvider = "DatosIdentificacionProsPJPN")
    @XrayTest(key = "CRED-6588")
    public void caso05UsuarioCreaUnaSolicitudParaClienteProspectoJuridicoNatural(String tipoId, String numeroIdentificacion) {
        getNuevoCaso(tipoId, numeroIdentificacion);
    }

//    Scenario: TC_03 Usuario categoriza la solicitud de crédito
//    Given que una solicitud de crédito requiere categorización
//    When se seleccione el tipo de solicitud
//    Then el sistema debe desplegar la lista detalle de solicitud

    @Test
    @XrayTest(key = "CRED-6586")
    public void caso03UsuarioCategorizaLaSolicitudDeCredito() {
        Home home = getDriverHome();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitudConId(DOCUMENT_TYPE_NIT, CLIENT_HU02_TC3);
    }

//    Scenario: TC_06 Mostrar campo dígito de verificación para NIT
//    Given que estamos en la pantalla de "Nuevo caso"
//    When seleccionamos el tipo de identificación NIT
//    Then el sistema deberá calcular el dígito de verificación
//    And mostrar el campo correspondiente

    @Test
    @XrayTest(key = "CRED-6589")
    public void caso06MostrarCampoDigitoDeVerificacionParaNit() {
        Home home = getDriverHome();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.validarDigVerif(DOCUMENT_TYPE_NIT, CLIENT_HU02_TC3);
    }

//    Scenario: TC_07 Mostrar opciones de tipos de modificación
//    Given que estamos en la pantalla de "Nuevo caso"
//    When se selecciona el tipo de solicitud Modificación
//    Then el sistema deberá mostrar las opciones de "Tipo Modificación"
//    And se podrá seleccionar mas de una opción

    @Test
    @XrayTest(key = "CRED-6590")
    public void caso07MostrarOpcionesDeTiposDeModificacion() {
        Home home = getDriverHome();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.validarTipoModif(DOCUMENT_TYPE_NIT, CLIENT_HU02_TC7);
    }

    /*@Test
    public void cancelarTotalCasosBizagi() {
        Home home = getDriverHome();
        home.cancelarCasos();
    }*/

    private Home getDriverHome() {
        getDriver().get(urlacceso);
        LoginBizagi login = new LoginBizagi();
        login.login(mail, password);
        return new Home();
    }

    private void getNuevoCaso(String tipoId, String numeroIdentificacion) {
        Home home = getDriverHome();
        home.abrirNuevoCaso();
        NuevoCaso nuevoCaso = new NuevoCaso();
        nuevoCaso.crearSolicitudConId(tipoId, numeroIdentificacion);
    }
}
