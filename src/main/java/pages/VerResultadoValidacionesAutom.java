package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BaseTest;

public class VerResultadoValidacionesAutom {

    private WebDriver driver;

    public VerResultadoValidacionesAutom() {
        this.driver = utils.BaseTest.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//label[text()='Ver Resultado Validaciones Automaticas']")
    private WebElement pantallaVerResultadoValidacionesAut;

    @FindBy(id = "menuListInbox")
    private WebElement inbox;

    @FindBy(xpath = "//span[@class='ui-bizagi-wp-app-inbox-activity-name' and contains(text(), 'Ver Resultado Validaciones Automaticas')]")
    private WebElement clickVerResultadoValidacionesAut;

    @FindBy(xpath = "//input[@id='combo-119813fa-f80e-4241-913a-bd3ba28a6f36']")
    private WebElement desplegarAccionSeguir;

    @FindBy(xpath = "//li[@id='opt-2']")
    private WebElement desistir;

    @FindBy(xpath = "//textarea[@class='ui-bizagi-render-text-extended']")
    private WebElement observaciones;

    @FindBy(xpath = "//input[@id='formButton1']")
    private WebElement siguiente;


    @FindBy(xpath = "//label[text()='SOLICITUD DESISTIDA']")
    private WebElement pantallaSolicitudDesistida;

    @FindBy(xpath = "//label[text()='EN RADICACION']")
    private WebElement pantallaSolicitudEnRadicacion;

    @FindBy(xpath = "//li[@id='opt-1']")
    private WebElement continuarSolicitud;

    @FindBy(xpath = "//label[text()='Radicar Solicitud PC']")
    private WebElement pantallaSRadicarSolicitudPc;

    @FindBy(xpath = "//label[text()='Registar Resultado Excepción Solicitada']")
    private WebElement pantallaRegistrarResultadoExcepcion;

    @FindBy(xpath = "//*[@id='combo-d2f6efc9-40d5-40f1-8dcd-b4908dd2bdd1']")
    private WebElement desplegarDecision;

    @FindBy(xpath = "//li[@id='opt-19']")
    private WebElement autorizarSolicitud;

    @FindBy(xpath = "//li[@id='opt-21']")
    private WebElement noAutorizarSolicitud;

    @FindBy(xpath = "//label[text()='Revisar Excepciones No Autorizadas']")
    private WebElement pantallaRevisarExcepcionesNoAutorizadas;

    @FindBy(xpath = "//input[@id='combo-5b780863-1834-43c4-8591-87b5ec7faf63']")
    private WebElement desplegarDetalleCausal;

    @FindBy(xpath = "//li[@id='opt-983']")
    private WebElement detalleCausalDevolucionAnalista;

    @FindBy(xpath = "//input[@id='combo-dd619da1-983f-4b91-9f4c-6aea2822b0cd']")
    private WebElement desplegarAccionSeguirNoAutorizadas;


    public boolean verificarPantallaResultadoValidacionesAut() {
        return BaseTest.isElementPresent(pantallaVerResultadoValidacionesAut);
    }

    public boolean verificarDesistimientoSolicitud() {
        return BaseTest.isElementPresent(pantallaSolicitudDesistida);
    }

    public boolean verificarDesistimiento() {
        return BaseTest.isElementPresent(pantallaSolicitudEnRadicacion);
    }

    public boolean verificarPantallaRadicarSolPc() {
        return BaseTest.isElementPresent(pantallaSRadicarSolicitudPc);
    }

    public boolean verificarPantallaRegistrarResultadoExc() {
        return BaseTest.isElementPresent(pantallaRegistrarResultadoExcepcion);
    }

    public boolean verificarPantallaRevisarExcepcionesNoAutorizadas() {
        return BaseTest.isElementPresent(pantallaRevisarExcepcionesNoAutorizadas);
    }

    public void irInbox() {
        BaseTest.esperarYClick(driver, inbox, 10);
        BaseTest.scrollAndClick(driver, clickVerResultadoValidacionesAut);
    }

    public void desistirSolicitud(String observacion) {
        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, desistir);
        BaseTest.scrollAndType(driver, observaciones, observacion);
        BaseTest.scrollAndClick(driver, siguiente);
    }

    public void desistirSolicitudConDetalle(String observacion) {
        BaseTest.scrollAndClick(driver, desplegarAccionSeguirNoAutorizadas);
        BaseTest.scrollAndClick(driver, desistir);
        BaseTest.scrollAndClick(driver, desplegarDetalleCausal);
        BaseTest.scrollAndClick(driver, detalleCausalDevolucionAnalista);
        BaseTest.scrollAndType(driver, observaciones, observacion);
        BaseTest.scrollAndClick(driver, siguiente);
    }

    public void continuarSolicitud(String observacion) {
        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, continuarSolicitud);
        BaseTest.scrollAndType(driver, observaciones, observacion);
        BaseTest.scrollAndClick(driver, siguiente);
    }

    public void autorizarSolicitud(String observacion) {
        BaseTest.scrollAndClick(driver, desplegarDecision);
        BaseTest.scrollAndClick(driver, autorizarSolicitud);
        BaseTest.scrollAndType(driver, observaciones, observacion);
        BaseTest.scrollAndClick(driver, siguiente);
    }

    public void noAutorizarSolicitud(String observacion) {
        BaseTest.scrollAndClick(driver, desplegarDecision);
        BaseTest.scrollAndClick(driver, noAutorizarSolicitud);
        BaseTest.scrollAndType(driver, observaciones, observacion);
        BaseTest.scrollAndClick(driver, siguiente);
    }


}
