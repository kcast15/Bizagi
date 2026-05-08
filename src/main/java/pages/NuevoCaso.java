package pages;


import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.BaseTest;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static utils.Constant.BADCRM_CLIENT_DOCUMENT;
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

public class NuevoCaso {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public NuevoCaso() {
        this.driver = utils.BaseTest.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        PageFactory.initElements(driver, this);

        tipoIdElementMap.put(DOCUMENT_TYPE_CC, idCedula);
        tipoIdElementMap.put(DOCUMENT_TYPE_CE, idCedulaExtranjeria);
        tipoIdElementMap.put(DOCUMENT_TYPE_TI, idTarjetaIdentidad);
        tipoIdElementMap.put(DOCUMENT_TYPE_RC, idRegistroCivil);
        tipoIdElementMap.put(DOCUMENT_TYPE_PS, idPasaporte);
        tipoIdElementMap.put(DOCUMENT_TYPE_RUT, idRut);
        tipoIdElementMap.put(DOCUMENT_TYPE_NIT, idNit);
        tipoIdElementMap.put(DOCUMENT_TYPE_PA, idPatrimonioAutonomo);
        tipoIdElementMap.put(DOCUMENT_TYPE_NEX, idNitExtranjeria);
        tipoIdElementMap.put(DOCUMENT_TYPE_ESN, idSociedadExtranjeraSinNit);
    }

    // Se localizan los elementos de la opcion "Tipo de solicitud"

    @FindBy(id = "combo-88b067ae-f3d7-43a2-ab27-d30ce4f56559")
    private WebElement desplegarTipoSolicitud;

    @FindBy(id = "opt-1")
    private WebElement tipoSolicitudNueva;

    @FindBy(id = "opt-2")
    private WebElement tipoSolicitudRenovacion;

    @FindBy(id = "opt-3")
    private WebElement tipoSolicitudModificacion;

    @FindBy(id = "opt-4")
    private WebElement tipoSolicitudGruposE;

    @FindBy(id = "opt-5")
    private WebElement tipoSolicitudNormalizacion;

    @FindBy(id = "opt-6")
    private WebElement tipoSolicitudAdicionComercial;

    @FindBy(id = "opt-7")
    private WebElement tipoSolicitudSoloOpEspecificas;

    @FindBy(id = "opt-8")
    private WebElement tipoSolicitudSoloOpEspecificasRenovacion;

    // Se localizan los elementos de la opcion "Tipo de solicitud"

    @FindBy(id = "combo-53a239f1-d490-4c39-9ca4-c688fc61046f")
    private WebElement desplegarDetalleSolicitud;

    @FindBy(id = "opt-1")
    private WebElement detalleSolicitudCupos;

    // Se localizan los elementos de la opcion "Es sucursal"

    @FindBy(xpath = "//*[@id='ui-bizagi-wp-app-render-form-content ']/div/div/div/div[1]/div/div/div[1]/div/div[3]/div/div/div[1]/div[3]/div[1]/label")
    private WebElement sucursalSi;

    @FindBy(xpath = "//*[@id='ui-bizagi-wp-app-render-form-content ']/div/div/div/div[1]/div/div/div[1]/div/div[3]/div/div/div[1]/div[3]/div[2]/label")
    private WebElement sucursalNo;

    // Se localizan los elementos de la opcion "Tipo de identificacion" 19

    @FindBy(id = "combo-c239a0e2-d632-4694-9307-c3252b7ba74d")
    private WebElement desplegarTipoId;

    @FindBy(id = "opt-1")
    private WebElement idCedula;

    @FindBy(id = "opt-2")
    private WebElement idCarneDiplomatico;

    @FindBy(id = "opt-3")
    private WebElement idCedulaExtranjeria;

    @FindBy(id = "opt-4")
    private WebElement idSociedadExtranjeraSinNit;

    @FindBy(id = "opt-5")
    private WebElement idFiducia;

    @FindBy(id = "opt-6")
    private WebElement idNitExtranjeria;

    @FindBy(id = "opt-7")
    private WebElement idNit;

    @FindBy(id = "opt-8")
    private WebElement idSinValidar;

    @FindBy(id = "opt-9")
    private WebElement idPatrimonioAutonomo;

    @FindBy(id = "opt-10")
    private WebElement idPermisoEspecialPermanencia;

    @FindBy(id = "opt-11")
    private WebElement idPermisoProteccionTemporal;

    @FindBy(id = "opt-12")
    private WebElement idPasaporte;

    @FindBy(id = "opt-13")
    private WebElement idRegistroCivil;

    @FindBy(id = "opt-14")
    private WebElement idRut;

    @FindBy(id = "opt-15")
    private WebElement idTarjetaIdentidad;

    @FindBy(id = "opt-16")
    private WebElement idTaxIdentificacion;

    @FindBy(id = "opt-301")
    private WebElement idTaxIdentificacion2;

    @FindBy(id = "opt-302")
    private WebElement idTaxIdentificacion3;

    @FindBy(id = "opt-303")
    private WebElement idTaxIdentificacion4;

    // Se localizan los elementos de la opcion "Numero identificacion"

    @FindBy(xpath = "//input[@class='ui-bizagi-render-text' and @aria-labelledby='label-a8225934-f4bb-42d1-83a2-7485441865a2']\n")
    private WebElement numeroId;

    // Se localiza el boton crear

    @FindBy(id = "formButton0")
    private WebElement botonCrear;

    @FindBy(xpath = "//label[normalize-space(text())='Complementar Solicitud Proyecto']")
    private WebElement creacionOk;

    @FindBy(xpath = "//label[normalize-space(text())='Existe como prospecto']")
    private WebElement indicadorClientePros; //PENDIENTE VALIDAR EN LA SIGUIENTE PANTALLA

    @FindBy(xpath = "//label[normalize-space(text())='Existe como cliente']")
    private WebElement indicadorClienteExist; //PENDIENTE VALIDAR EN LA SIGUIENTE PANTALLA

    @FindBy(xpath = "//label[normalize-space(text())='Bloqueado']")
    private WebElement indicadorClienteBloq; //PENDIENTE VALIDAR EN LA SIGUIENTE PANTALLA

    @FindBy(xpath = "//div[contains(@class, 'ui-bizagi-control')]//label[@class='readonly-control']")
    private WebElement digVerif;

    @FindBy(id = "M_Solicitud_kmDetalleSolicitud_xModificaciones")
    private WebElement opcionesModif;


    @FindBy(xpath = "//*[@id='M_Solicitud_kmDetalleSolicitud_xModificaciones']/div/div[1]/span[2]")
    private WebElement modifCreada; //PENDIENTE VALIDAR EN LA SIGUIENTE PANTALLA


    @FindBy(xpath = "//*[@id='M_Solicitud_kmDetalleSolicitud_xModificaciones']/div/div[2]/div[1]/table/tbody/tr[1]/td[4]/div/div/span/div/label")
    private WebElement modifUno;

    @FindBy(xpath = "//*[@id='M_Solicitud_kmDetalleSolicitud_xModificaciones']/div/div[2]/div[1]/table/tbody/tr[2]/td[4]/div/div/span/div/label")
    private WebElement modifDos;


    @FindBy(xpath = "//*[@id='M_Solicitud_kmDetalleSolicitud_xModificaciones']/div/div[2]/div[1]/table/tbody/tr[1]/td[3]/div/div/div")
    private WebElement modifUnoCreada; //PENDIENTE VALIDAR EN LA SIGUIENTE PANTALLA


    @FindBy(xpath = "//*[@id='M_Solicitud_kmDetalleSolicitud_xModificaciones']/div/div[2]/div[1]/table/tbody/tr[2]/td[3]/div/div/div")
    private WebElement modifDosCreada; //PENDIENTE VALIDAR EN LA SIGUIENTE PANTALLA

    @FindBy(xpath = "//div[contains(@class, 'ui-bizagi-form-process-path')]//p[contains(text(), 'Radicación Proyecto Crediticio BdB  ›  Informar Bloqueo Cliente o PC')]")
    private WebElement msgCliBloq; //PENDIENTE VALIDAR EN LA SIGUIENTE PANTALLA

    @FindBy(xpath = "//label[text()='SOLICITUD FINALIZADA']")
    private WebElement msgFinalizarSoliCurso; //PENDIENTE VALIDAR EN LA SIGUIENTE PANTALLA

    @FindBy(xpath = "//p[contains(text(), 'Radicación Proyecto Crediticio BdB  ›  Informar Solicitudes en Curso')]")
    private WebElement msgInformSolCurso; //PENDIENTE VALIDAR EN LA SIGUIENTE PANTALLA

    @FindBy(xpath = "//input[@id='formButton1']")
    private WebElement botonSiguiente; //PENDIENTE VALIDAR EN LA SIGUIENTE PANTALLA

    @FindBy(xpath = "//div[contains(@class, 'ui-bizagi-render-control')]//label[@class='readonly-control' and text()='S']")
    private WebElement clientePCBloq;

    private final Map<String, WebElement> tipoIdElementMap = new HashMap<>();


    public void seleccionarTipoId(String tipoId) {
        wait.until(ExpectedConditions.elementToBeClickable(desplegarTipoId)).click();

        if (tipoIdElementMap.containsKey(tipoId)) {
            WebElement tipoIdElemento = wait.until(ExpectedConditions.elementToBeClickable((tipoIdElementMap.get(tipoId))));
            tipoIdElemento.click();
        } else {
            throw new IllegalArgumentException("❌ Tipo de ID no soportado: " + tipoId);
        }
    }

    public void crearSolicitud(String tipoId, String numeroIdentificacion) {
        BaseTest.scrollAndClick(driver, desplegarTipoSolicitud);
        BaseTest.scrollAndClick(driver, tipoSolicitudNueva);
        BaseTest.scrollAndClick(driver, desplegarDetalleSolicitud);
        BaseTest.scrollAndClick(driver, detalleSolicitudCupos);
        BaseTest.scrollAndClick(driver, sucursalNo);
        seleccionarTipoId(tipoId);
        BaseTest.scrollAndType(driver, numeroId, numeroIdentificacion);
        numeroId.sendKeys(Keys.TAB);
        BaseTest.scrollAndClick(driver, botonCrear);
    }

    public void crearSolicitudGrupo(String tipoId, String numeroIdentificacion) {
        BaseTest.scrollAndClick(driver, desplegarTipoSolicitud);
        BaseTest.scrollAndClick(driver, tipoSolicitudGruposE);
        BaseTest.scrollAndClick(driver, desplegarDetalleSolicitud);
        BaseTest.scrollAndClick(driver, detalleSolicitudCupos);
        BaseTest.scrollAndClick(driver, sucursalNo);
        seleccionarTipoId(tipoId);
        BaseTest.scrollAndType(driver, numeroId, numeroIdentificacion);
        numeroId.sendKeys(Keys.TAB);
        BaseTest.scrollAndClick(driver, botonCrear);

    }

    public void crearSolicitudConId(String tipoId, String numeroIdentificacion) {

        BaseTest.scrollAndClick(driver, desplegarTipoSolicitud);
        BaseTest.scrollAndClick(driver, tipoSolicitudNueva);

        Assert.assertTrue(BaseTest.isElementPresent(desplegarDetalleSolicitud), "No se encuentra el campo Detalle solicitud");

        BaseTest.scrollAndClick(driver, desplegarDetalleSolicitud);
        BaseTest.scrollAndClick(driver, detalleSolicitudCupos);
        BaseTest.scrollAndClick(driver, sucursalNo);
        seleccionarTipoId(tipoId);
        BaseTest.scrollAndType(driver, numeroId, numeroIdentificacion);
        numeroId.sendKeys(Keys.TAB);
        BaseTest.scrollAndClick(driver, botonCrear);

        Assert.assertTrue(BaseTest.isElementPresent(creacionOk), "La creacion no fue exitosa");

        List<String> naturalesList = new ArrayList<>();
        naturalesList.add("7167176");
        naturalesList.add("558779");
        naturalesList.add("9965071151");
        naturalesList.add("35785764");
        naturalesList.add("51834173");
        naturalesList.add("626478799");
        naturalesList.add("800723001");
        naturalesList.add("400075121");
        naturalesList.add("7586721038");
        naturalesList.add("329770");
        boolean result = false;
        for (String natural : naturalesList) {
            if (numeroIdentificacion.equals(natural)) {
                result = true;
                break;
            }
        }

        if (result) {
            Assert.assertTrue(BaseTest.isElementPresent(indicadorClientePros), "El indicador prospecto no aparece");
        } else if (numeroIdentificacion.equals(BADCRM_CLIENT_DOCUMENT)) {
            Assert.assertTrue(BaseTest.isElementPresent(indicadorClienteBloq), "El indicador bloqueadp no aparece");
        } else {
            Assert.assertTrue(BaseTest.isElementPresent(indicadorClienteExist), "El indicador cliente no aparece");
        }


    }


    public boolean validacionMsgBloq() {
        return BaseTest.isElementPresent(msgCliBloq);
    }

    public boolean validacionCreacionOk() {
        return BaseTest.isElementPresent(creacionOk);
    }

    public boolean validacionMsgBloqPC() {
        return BaseTest.isElementPresent(clientePCBloq);
    }

    public boolean msgInformarSolicitudCurso() {
        return BaseTest.isElementPresent(msgInformSolCurso);
    }

    public boolean msgInformarCancelaSolicitudCurso() {
        return BaseTest.isElementPresent(msgFinalizarSoliCurso);
    }

    public void darClikSiguiente() {
        BaseTest.scrollAndClick(driver, botonSiguiente);
    }

    public void validarDigVerif(String tipoId, String numeroIdentificacion) {

        BaseTest.scrollAndClick(driver, desplegarTipoSolicitud);
        BaseTest.scrollAndClick(driver, tipoSolicitudNueva);

        Assert.assertTrue(BaseTest.isElementPresent(desplegarDetalleSolicitud), "No se encuentra el campo Detalle solicitud");

        BaseTest.scrollAndClick(driver, desplegarDetalleSolicitud);
        BaseTest.scrollAndClick(driver, detalleSolicitudCupos);
        BaseTest.scrollAndClick(driver, sucursalNo);
        seleccionarTipoId(tipoId);
        BaseTest.scrollAndType(driver, numeroId, numeroIdentificacion);
        numeroId.sendKeys(Keys.TAB);
        Assert.assertTrue(BaseTest.isElementPresent(digVerif));

    }

    public void validarTipoModif(String tipoId, String numeroIdentificacion) {

        BaseTest.scrollAndClick(driver, desplegarTipoSolicitud);
        BaseTest.scrollAndClick(driver, tipoSolicitudModificacion);
        BaseTest.scrollAndClick(driver, desplegarDetalleSolicitud);
        BaseTest.scrollAndClick(driver, detalleSolicitudCupos);
        BaseTest.scrollAndClick(driver, sucursalNo);

        Assert.assertTrue(BaseTest.isElementPresent(opcionesModif), "No se encuentraron opciones de modificacion");

        BaseTest.scrollAndClick(driver, modifUno);
        BaseTest.scrollAndClick(driver, modifDos);

        seleccionarTipoId(tipoId);
        BaseTest.scrollAndType(driver, numeroId, numeroIdentificacion);
        numeroId.sendKeys(Keys.TAB);
        BaseTest.scrollAndClick(driver, botonCrear);

        Assert.assertTrue(BaseTest.isElementPresent(creacionOk), "La creacion no fue exitosa");
        wait.until(ExpectedConditions.visibilityOf(modifCreada));

        Assert.assertTrue(BaseTest.isElementPresent(modifCreada), "No se encontró la seccion de modificaciones");
        Assert.assertTrue(BaseTest.isElementPresent(modifUnoCreada), "No se encontró la modificacion uno seleccionada.");
        Assert.assertTrue(BaseTest.isElementPresent(modifDosCreada), "No se encontró la modificacion dos seleccionada.");

    }
}


