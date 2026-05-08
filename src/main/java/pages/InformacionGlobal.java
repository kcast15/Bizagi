package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.BaseTest;

import java.time.Duration;

public class InformacionGlobal {

    private static final Logger LOGGER = LoggerFactory.getLogger(InformacionGlobal.class);

    private WebDriver driver;

    public InformacionGlobal() {
        this.driver = utils.BaseTest.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "/html/body/div[3]/div[3]/div/div/div/div[3]/div/div[2]/div/div/div/div/div/div/div[1]/div/div/div/div[1]/span/label")
    private WebElement pantallaInformacionGlobal;

    @FindBy(xpath = "//label[text()='SOLICITUD FINALIZADA']")
    private WebElement solicitudFinalizada;

    @FindBy(xpath = "//label[text()='SOLICITUD DESISTIDA']")
    private WebElement solicitudDesistida;

    @FindBy(xpath = "//label[text()='Número PC Draft']/parent::span/following-sibling::div//label[@class='readonly-control']")
    private WebElement labelNumeroPc;

    public boolean verificarPantallaFinalizarRadicacion() {
        return BaseTest.isElementPresent(solicitudFinalizada);
    }

    public boolean verificarPantallaSolicitudDesistida() {
        return BaseTest.isElementPresent(solicitudDesistida);
    }

    public boolean verificarPantallaInformacionGlobal() {
        return BaseTest.isElementPresent(pantallaInformacionGlobal);
    }

    public String obtenerNumeroPc() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(labelNumeroPc));

        String numeroPc = labelNumeroPc.getText().trim();
        LOGGER.info("✅ Número PC capturado correctamente: " + numeroPc);
        return numeroPc;
    }


}
