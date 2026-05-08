package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BaseTest;

public class AutorizarModGrupo {
    private WebDriver driver;

    public AutorizarModGrupo() {
        this.driver = utils.BaseTest.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//label[normalize-space(text())='Autorizar Modificación Grupo Económico']")
    private WebElement pantallaAutorizarModGrupo;

    @FindBy(xpath = "//input[@id='combo-2b48c7f3-c4b7-4666-ad12-f6d229acd3d7']")
    private WebElement desplegarAccionSeguir;

    @FindBy(xpath = "//li[@id='opt-1']")
    private WebElement accionContinuar;

    @FindBy(xpath = "//li[@id='opt-5']")
    private WebElement accionDevolver;

    @FindBy(xpath = "//textarea[@class='ui-bizagi-render-text-extended']")
    private WebElement observaciones;

    @FindBy(xpath = "//*[@id='formButton1']")
    private WebElement botonSiguiente;

    public boolean verificarPantallaAutorizarMod() {
        return BaseTest.isElementPresent(pantallaAutorizarModGrupo);
    }

    public void continuarSolicitud(String observacion) {
        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, accionContinuar);
        enviarObservacion(observacion);
    }

    public void devolverSolicitud(String observacion) {
        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, accionDevolver);
        enviarObservacion(observacion);
    }

    private void enviarObservacion(String observacion) {
        BaseTest.scrollAndType(driver, observaciones, observacion);
        BaseTest.scrollAndClick(driver, botonSiguiente);
    }


}
