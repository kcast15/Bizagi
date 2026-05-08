package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BaseTest;

public class GrabarGrupo {

    private WebDriver driver;

    public GrabarGrupo() {
        this.driver = utils.BaseTest.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//label[normalize-space(text())='Grabar Grupos Económico en PC']")
    private WebElement pantallaGrabarGrupo;

    @FindBy(xpath = "//input[@id='combo-a91c11a8-ab4d-480d-ae7e-761caf727c95']")
    private WebElement desplegarAccionSeguir;

    @FindBy(xpath = "//li[@id='opt-1']")
    private WebElement accionContinuar;

    @FindBy(xpath = "//li[@id='opt-16']")
    private WebElement accionConsultarGrupo;

    @FindBy(xpath = "//textarea[@class='ui-bizagi-render-text-extended']")
    private WebElement observaciones;

    @FindBy(xpath = "//*[@id='formButton1']")
    private WebElement botonSiguiente;

    public boolean verificarPantallaGrabarGrupo() {
        return BaseTest.isElementPresent(pantallaGrabarGrupo);
    }

    public void continuarSolicitud(String observacion) {
        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, accionContinuar);
        BaseTest.scrollAndType(driver, observaciones, observacion);
        BaseTest.scrollAndClick(driver, botonSiguiente);
    }

    public void consultarGrupo(String observacion) {
        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, accionConsultarGrupo);
        BaseTest.scrollAndType(driver, observaciones, observacion);
        BaseTest.scrollAndClick(driver, botonSiguiente);
    }

}
