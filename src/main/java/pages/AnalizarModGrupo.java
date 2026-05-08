package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BaseTest;

public class AnalizarModGrupo {

    private WebDriver driver;

    public AnalizarModGrupo() {
        this.driver = utils.BaseTest.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//label[normalize-space(text())='Analizar Modificación Grupo Económico']")
    private WebElement pantallaAnalizarModGrupo;

    @FindBy(xpath = "//input[@id='combo-cd18df74-9b2d-4c76-a944-9d97d750ab96']")
    private WebElement desplegarAccionSeguir;

    @FindBy(xpath = "//li[@id='opt-1']")
    private WebElement accionContinuar;

    @FindBy(xpath = "//li[@id='opt-15']")
    private WebElement accionConsultarBasica;

    @FindBy(xpath = "//li[@id='opt-5']")
    private WebElement accionDevolver;

    @FindBy(xpath = "//textarea[@class='ui-bizagi-render-text-extended']")
    private WebElement observaciones;

    @FindBy(xpath = "//*[@id='formButton1']")
    private WebElement botonSiguiente;


    public boolean verificarPantallaAnalizarMod() {
        return BaseTest.isElementPresent(pantallaAnalizarModGrupo);
    }

    public void continuarSolicitud(String observacion) {
        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, accionContinuar);
        enviarObservacion(observacion);
    }

    private void enviarObservacion(String observacion) {
        BaseTest.scrollAndType(driver, observaciones, observacion);
        BaseTest.scrollAndClick(driver, botonSiguiente);
    }

    public void devolverSolicitud(String observacion) {
        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, accionDevolver);
        enviarObservacion(observacion);
    }

    public void consultarBasica(String observacion) {
        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, accionConsultarBasica);
        BaseTest.scrollAndType(driver, observaciones, observacion);
        BaseTest.scrollAndClick(driver, botonSiguiente);
    }
}
