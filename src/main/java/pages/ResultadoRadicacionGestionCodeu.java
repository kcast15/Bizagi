package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BaseTest;

public class ResultadoRadicacionGestionCodeu {

    private WebDriver driver;

    public ResultadoRadicacionGestionCodeu() {
        this.driver = utils.BaseTest.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//label[normalize-space(text())='Ver Resultado Radicación y Gestión Codeu']")
    private WebElement pantallaGestionCodeu;

    @FindBy(xpath = "//a[@title='Codeudores']//label[text()='Codeudores']")
    private WebElement pestanaCodeudores;

    @FindBy(xpath = "//label[normalize-space(text())='8008008333']")
    private WebElement empresa33;

    @FindBy(xpath = "//label[normalize-space(text())='8008008340']")
    private WebElement empresa34;

    @FindBy(xpath = "//div[@id='M_Solicitud_xCodeudores']//div[@data-bizagi-component='emptyTable']//label[normalize-space(.)='No hay registros']")
    private WebElement noHayCodeudores;

    @FindBy(xpath = "//span[contains(normalize-space(), 'Gestión Codeudores BdB')]")
    private WebElement seGeneroValidacionCodeudores;

    @FindBy(xpath = "//input[@id='combo-120af309-3953-4755-a528-a07d22e0eb05']")
    private WebElement desplegarAccionSeguir;

    @FindBy(xpath = "//li[@id='opt-2']")
    private WebElement desistir;

    @FindBy(xpath = "//li[@id='opt-1']")
    private WebElement continuarSolicitud;

    @FindBy(xpath = "//input[@aria-labelledby='label-d3ffe354-1366-4b1f-9e41-bb31f242e1a0']")
    private WebElement desplegarCausal;

    @FindBy(xpath = "//li[@id='opt-983']")
    private WebElement devolucionAnalista;

    @FindBy(xpath = "//textarea[contains(@class, 'ui-bizagi-render-text-extended')]")
    private WebElement observacion;

    @FindBy(xpath = "//input[@type='button' and @value='Siguiente']")
    private WebElement siguiente;

    @FindBy(xpath = "//label[normalize-space(text())='SOLICITUD DESISTIDA']")
    private WebElement validacionSolicitudDesistida;

    public boolean verificarPantallaGestionCodeu() {
        return BaseTest.isElementPresent(pantallaGestionCodeu);
    }

    public boolean verificarPantallaDesistimientoSolicitud() {
        return BaseTest.isElementPresent(validacionSolicitudDesistida);
    }

    public boolean verificarQueNoSeConsultaronCodeudores() {
        return BaseTest.isElementPresent(noHayCodeudores);
    }

    public boolean existeCodeudorUno() {
        return BaseTest.isElementPresent(empresa33);
    }

    public boolean existeCodeudorDos() {
        return BaseTest.isElementPresent(empresa34);
    }

    public void abrirPestanaCodeudores() {
        BaseTest.scrollAndClick(driver, pestanaCodeudores);
    }

    public boolean verificarValidacionesCodeudores() {
        return BaseTest.isElementPresent(seGeneroValidacionCodeudores);
    }

    public void desistirSolicitud(String observaciones) {
        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, desistir);
        BaseTest.scrollAndClick(driver, desplegarCausal);
        BaseTest.scrollAndClick(driver, devolucionAnalista);
        BaseTest.scrollAndType(driver, observacion, observaciones);
        BaseTest.scrollAndClick(driver, siguiente);
    }

    public void continuarSolicitud(String observaciones) {
        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, continuarSolicitud);
        BaseTest.scrollAndType(driver, observacion, observaciones);
        BaseTest.scrollAndClick(driver, siguiente);
    }
}
