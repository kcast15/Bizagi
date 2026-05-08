package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BaseTest;


public class Home {
    private WebDriver driver;

    public Home() {
        this.driver = utils.BaseTest.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "menuListNew")
    private WebElement desplegarNuevoCaso;

    @FindBy(xpath = "//li[@class='process' and span[text()='Solicitud Proyecto Crediticio BdB']]")
    private WebElement nuevoCaso;

    @FindBy(xpath = "//li[@class='process' and span[text()='Agendamiento Comité BdB']]")
    private WebElement agendarComite;

    @FindBy(id = "menuListInbox")
    private WebElement inbox;

    @FindBy(id = "user")
    private WebElement config;

    @FindBy(id = "logout")
    private WebElement logout;

    @FindBy(xpath = "//li[@id='menuListAdmin']")
    private WebElement settings;

    @FindBy(xpath = "//li[@data-id='groupCategory1']//span[text()='Administración de procesos']")
    private WebElement adminProceso;

    @FindBy(xpath = "//li[@data-id='CaseAdmin']//span[text()='Casos']")
    private WebElement casos;

    @FindBy(xpath = "//li[@id='deleteCasesTab']")
    private WebElement tabCancelarCasos;

    @FindBy(xpath = "//button[@id='btn-admin-cases-invalidate']")
    private WebElement botonCancelarCasosBizagi;

    @FindBy(xpath = "//button[span[text()='Aceptar']]")
    private WebElement aceptar;

    @FindBy(xpath = "//*[@id='toast-container']/div/div[2]")
    private WebElement confirmCancelarCasos;

    public void abrirNuevoCaso() {

        BaseTest.scrollAndClick(driver, desplegarNuevoCaso);
        BaseTest.scrollAndClick(driver, nuevoCaso);
    }

    public void cancelarCasos() {

        BaseTest.scrollAndClick(driver, settings);
        BaseTest.scrollAndClick(driver, adminProceso);
        BaseTest.scrollAndClick(driver, casos);
        BaseTest.scrollAndClick(driver, tabCancelarCasos);
        BaseTest.scrollAndClick(driver, botonCancelarCasosBizagi);
        BaseTest.scrollAndClick(driver, aceptar);
        BaseTest.scrollAndClick(driver, confirmCancelarCasos);
    }


}
