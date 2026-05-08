package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BaseTest;

public class ConsultaGrafica {

    private WebDriver driver;

    public ConsultaGrafica() {
        this.driver = utils.BaseTest.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[text()='Consulta Gráfica']")
    private WebElement pantallaConsultaGrafica;

    @FindBy(xpath = "//div[@id='deffff7f-a9d6-4733-a187-aab73acdefcd']//span[@class='bz-gq-subcases-icon' and text()='5']")
    private WebElement participantesConsultadosListas;

    @FindBy(xpath = "//*[@id='daeb768a-8036-4c33-8993-0c24312ed825']/div[1]")
    private WebElement dragable;

    @FindBy(xpath = "//*[@id='56cf71d1-11ba-4514-9eed-e84c395f38ac']/div[1]")
    private WebElement dragable2;

    @FindBy(xpath = "//*[@id='71c66920-53f3-451e-8403-6a90df5cad01']/div[1]")
    private WebElement dragable3;

    @FindBy(xpath = "//*[@id='1e201dab-296e-4208-8e85-e6b2d83b5c82']/div[1]")
    private WebElement dragable4;

    @FindBy(xpath = "//*[@id='deffff7f-a9d6-4733-a187-aab73acdefcd']/div[1]")
    private WebElement dragable5;

    public boolean verificarPantallaConsultaGrafica() {
        return BaseTest.isElementPresent(pantallaConsultaGrafica);
    }

    public boolean verificarParticipantesConsultadosListas() {
        return BaseTest.isElementPresent(participantesConsultadosListas);
    }

    public void visualizarListaRestrictiva() {
        BaseTest.scrollAndClick(driver, dragable);
        Actions actions = new Actions(driver);
        actions.clickAndHold(dragable).moveByOffset(-450, 0).release().perform();
        actions.clickAndHold(dragable2).moveByOffset(-650, 0).release().perform();
        actions.clickAndHold(dragable3).moveByOffset(-650, 0).release().perform();
        actions.clickAndHold(dragable4).moveByOffset(-650, 0).release().perform();
        actions.clickAndHold(dragable5).moveByOffset(-650, 0).release().perform();

    }
}
