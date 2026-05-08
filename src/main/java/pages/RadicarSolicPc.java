package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BaseTest;

public class RadicarSolicPc {

    private WebDriver driver;

    public RadicarSolicPc() {
        this.driver = utils.BaseTest.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//label[normalize-space(text())='Radicar Solicitud PC']")
    private WebElement pantallaRadicarSolicPc;

    @FindBy(xpath = "//*[@id='ui-bizagi-wp-project-plan-content-dashboard']/div/div/div/div[2]/div[1]/div/div/div[5]/div/div/div/div[2]/div/div/div/div/div/div[1]/div[3]/div[1]/label")
    private WebElement registroVariablesSi;

    @FindBy(xpath = "//*[@id='ui-bizagi-wp-project-plan-content-dashboard']/div/div/div/div[2]/div[1]/div/div/div[5]/div/div/div/div[2]/div/div/div/div/div/div[1]/div[3]/div[2]/label")
    private WebElement registroVariablesNo;

    @FindBy(xpath = "//*[@id='ui-bizagi-wp-project-plan-content-dashboard']/div/div/div/div[2]/div[1]/div/div/div[6]/div/div/div/div[1]/div/div/div/div[1]/div[3]/div[1]/label")
    private WebElement solicitaConstructorSi;

    @FindBy(xpath = "//*[@id='ui-bizagi-wp-project-plan-content-dashboard']/div/div/div/div[2]/div[1]/div/div/div[6]/div/div/div/div[1]/div/div/div/div[1]/div[3]/div[2]/label")
    private WebElement solicitaConstructorNo;

    @FindBy(xpath = "//*[@id='ui-bizagi-wp-project-plan-content-dashboard']/div/div/div/div[2]/div[1]/div/div/div[6]/div/div/div/div[2]/div/div/div/div[1]/div[3]/div[1]/label")
    private WebElement tieneConstructorSi;

    @FindBy(xpath = "//*[@id='ui-bizagi-wp-project-plan-content-dashboard']/div/div/div/div[2]/div[1]/div/div/div[6]/div/div/div/div[2]/div/div/div/div[1]/div[3]/div[2]/label")
    private WebElement tieneConstructorNo;

    @FindBy(xpath = "//input[@id='formButton1']")
    private WebElement siguiente;


    public boolean verificarPantallaRadicarSolicPc() {
        return BaseTest.isElementPresent(pantallaRadicarSolicPc);
    }

    public void caminoFelizRadicarSolicitudPc() {
        BaseTest.scrollAndClick(driver, registroVariablesNo);
        BaseTest.scrollAndClick(driver, solicitaConstructorNo);
        BaseTest.scrollAndClick(driver, tieneConstructorNo);
        BaseTest.scrollAndClick(driver, siguiente);
    }


}
