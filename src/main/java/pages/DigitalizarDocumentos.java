package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BaseTest;

public class DigitalizarDocumentos {

    private WebDriver driver;

    public DigitalizarDocumentos() {
        this.driver = utils.BaseTest.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//label[normalize-space(text())='Digitalizar Documentos']")
    private WebElement pantallaDigitalizarDocumentos;

    @FindBy(xpath = "//input[@type='button' and @value='Siguiente']")
    private WebElement botonSiguiente;

    @FindBy(xpath = "//tr[contains(@class, 'ui-bizagi-grid-grouped-header')]//label[text()='TITULAR']")
    private WebElement seccionDocumentosDeudor;

    @FindBy(xpath = "//tr[contains(@class, 'ui-bizagi-grid-grouped-header')]//label[text()='CODEUDOR']")
    private WebElement seccionDocumentosCodeudor;

    @FindBy(xpath = "//a[text()='Modulo Gestión Documental']")
    private WebElement enlaceModuloGestionDocuental;

    @FindBy(xpath = "//*[@id='bizagi-id']")
    private WebElement pantallaModuloGestionDocuental;

    @FindBy(xpath = "//i[@ptooltip='Todos los documentos obligatorios se encuentran en OnBase']")
    private WebElement listaDeChequeoOk;

    @FindBy(xpath = "//label[normalize-space(text())='Digitalizar Documentos Devueltos']")
    private WebElement pantallaDigitalizarDocumentosDevueltos;

    public boolean verificarPantallaDigitalizarDoc() {
        return BaseTest.isElementPresent(pantallaDigitalizarDocumentos);
    }

    public boolean verificarPantallaDigitalizarDocDevueltos() {
        return BaseTest.isElementPresent(pantallaDigitalizarDocumentosDevueltos);
    }

    public boolean verificarListaDeChequeoOk() {
        return BaseTest.isElementPresent(listaDeChequeoOk);
    }

    public boolean verificarPantallaModuloGestionDocuental() {
        return BaseTest.isElementPresent(pantallaModuloGestionDocuental);
    }

    public boolean verificarSeccionDocumentosDeudor() {
        return BaseTest.isElementPresent(seccionDocumentosDeudor);
    }

    public boolean verificarSeccionDocumentosCodeudor() {
        return BaseTest.isElementPresent(seccionDocumentosCodeudor);
    }

    public void avanzarSolicitud() {
        BaseTest.scrollAndClick(driver, botonSiguiente);
    }

    public void abrirModuloGestionDocumental() {
        BaseTest.scrollAndClick(driver, enlaceModuloGestionDocuental);
    }

}
