package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.BaseTest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class LoginBizagi {

    private final WebDriver driver;

    public LoginBizagi() {
        this.driver = utils.BaseTest.getDriver();
        PageFactory.initElements(driver, this);
    }

    private static final Logger LOGGER = LoggerFactory.getLogger(LoginBizagi.class);

    // Localizadores

    @FindBy(name = "loginfmt")
    private WebElement usernameInput;

    @FindBy(xpath = "//*[@id='idSIButton9']")
    private WebElement nextButtonUsername;

    @FindBy(name = "passwd")
    private WebElement passwordInput;

    @FindBy(id = "idSIButton9")
    private WebElement nextButtonPassword;

    @FindBy(id = "menuListInbox")
    private WebElement exitoso;

    @FindBy(id = "passwordError")
    private WebElement error;

    @FindBy(id = "js-btn-keep-session-open")
    private WebElement timeout;

    @FindBy(id = "user")
    private WebElement config;

    @FindBy(id = "logout")
    private WebElement logOut;

    public void login(String username, String password) {
        BaseTest.scrollAndType(driver, usernameInput, username);
        BaseTest.scrollAndClick(driver, nextButtonUsername);
        BaseTest.scrollAndType(driver, passwordInput, password);
        BaseTest.scrollAndClick(driver, nextButtonPassword);
    }

    public boolean loginExitoso() {
        return BaseTest.isElementPresent(exitoso);
    }

    public boolean loginError() {
        return BaseTest.isElementPresent(error);
    }

    public void inactivitySession(String username, String password) {
        BaseTest.scrollAndType(driver, usernameInput, username);
        BaseTest.scrollAndClick(driver, nextButtonUsername);
        BaseTest.scrollAndType(driver, passwordInput, password);
        BaseTest.scrollAndClick(driver, nextButtonPassword);
        new WebDriverWait(driver, Duration.ofMinutes(9))
                .until(ExpectedConditions.visibilityOf(timeout));
    }

    public void closeManual(String username, String password) {
        BaseTest.scrollAndType(driver, usernameInput, username);
        BaseTest.scrollAndClick(driver, nextButtonUsername);
        BaseTest.scrollAndType(driver, passwordInput, password);
        BaseTest.scrollAndClick(driver, nextButtonPassword);
        BaseTest.isElementPresent(exitoso);
        BaseTest.scrollAndClick(driver, config);
        BaseTest.scrollAndClick(driver, logOut);
        boolean urlCambio = new WebDriverWait(driver, Duration.ofSeconds(60))
                .until(ExpectedConditions.urlContains("login"));
        if (urlCambio) {
            LOGGER.info("✅ Logout exitoso.");
        }
    }
}
