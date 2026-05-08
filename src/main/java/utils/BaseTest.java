package utils;

import org.openqa.selenium.support.ui.Wait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.InvalidElementStateException;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.Set;

public class BaseTest {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public static WebDriver getDriver() {

        return DRIVER.get();
    }

    public static final Logger LOGGER = LoggerFactory.getLogger(BaseTest.class);

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--force-device-scale-factor=0.8"); // Zoom al 90%

        DRIVER.set(new ChromeDriver(options));
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
    }

    @AfterMethod
    public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit();
            DRIVER.remove();
        }
    }

    public static boolean isElementStale(WebElement element) {
        try {
            element.isDisplayed(); // Intentamos acceder al elemento
            return false; // Si no lanza excepción, el elemento sigue en el DOM
        } catch (StaleElementReferenceException e) {
            return true; // Si lanza excepción, el elemento es stale
        }
    }

    public static String getXPath(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) DRIVER.get();
        String script = "function getPath(element) { "
                + "   if (element.id !== '') return '//*[@id=\"' + element.id + '\"]'; "
                + "   if (element === document.body) return '/html/body'; "
                + "   var ix = 0; "
                + "   var siblings = element.parentNode.childNodes; "
                + "   for (var i = 0; i < siblings.length; i++) { "
                + "       var sibling = siblings[i]; "
                + "       if (sibling === element) "
                + "           return getPath(element.parentNode) + '/' + element.tagName.toLowerCase() + '[' + (ix + 1) + ']'; "
                + "       if (sibling.nodeType === 1 && sibling.tagName === element.tagName) ix++; "
                + "   } "
                + "} "
                + "return getPath(arguments[0]);";

        return (String) js.executeScript(script, element);
    }

    public static boolean isElementPresent(WebElement element) {
        String xpath = getXPath(element); // 🔍 Obtenemos el XPath del elemento

        FluentWait<WebDriver> fluentWait = new FluentWait<>(getDriver())
                .withTimeout(Duration.ofSeconds(30)) // ⏳ Esperamos hasta 30s
                .pollingEvery(Duration.ofMillis(200)) // 🔄 Revisamos cada 500ms
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

        try {
            return fluentWait.until(driver -> {
                WebElement refreshedElement = element; // 🔹 Creamos nueva variable para evitar modificar `element`

                if (isElementStale(refreshedElement)) { // ❓ Si es Stale, lo buscamos de nuevo
                    LOGGER.info("🔄 Elemento Stale, buscando nuevamente...");
                    refreshedElement = driver.findElement(By.xpath(xpath)); // 🔎 Volvemos a localizar el elemento
                }

                if (refreshedElement.isDisplayed()) { // ✅ Verificamos si está visible
                    LOGGER.info("✅ Elemento encontrado con éxito: {}", xpath);
                    return true;
                }
                return false;
            });

        } catch (TimeoutException e) {
            LOGGER.info("❌ Elemento no encontrado después de 30s: {}", xpath);
            return false;
        }
    }
/*
    // 🔥 Método mejorado para hacer scroll y click con validación previa
    public static void scrollAndClick(WebDriver driver, WebElement element) {
        String xpath = getXPath(element);
        LOGGER.info("XPATH:"+xpath);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

        for (int i = 0; i < 3; i++) {
            try {
                element = driver.findElement(By.xpath(xpath)); // Reubicar el elemento si es Stale

                wait.until(ExpectedConditions.elementToBeClickable(element));
                ((JavascriptExecutor) driver)
                        .executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", element);

                realizarClick(driver, element, i);
                return;
            } catch (StaleElementReferenceException e) {
                LOGGER.info("🔄 Elemento Stale, reintentando intento {}", (i + 1));
            }
        }
        throw new NoSuchElementException("❌ No se pudo hacer click después de 3 intentos.");
    }
 */
public static void scrollAndClick(WebDriver driver, WebElement element) {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

    for (int i = 0; i < 3; i++) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", element);

            realizarClick(driver, element, i);
            return;
        } catch (StaleElementReferenceException e) {
            LOGGER.info("🔄 Elemento Stale, reintentando intento {}", (i + 1));
        }
    }
    throw new NoSuchElementException("❌ No se pudo hacer click después de 3 intentos.");
}

    private static void realizarClick(WebDriver driver, WebElement element, int i) {
        try {
            element.click();
            LOGGER.info("✅ Click realizado con éxito en intento {}", (i + 1));
        } catch (ElementClickInterceptedException e) {
            LOGGER.info("⚠️ Click bloqueado, usando `Actions`.");
            new Actions(driver).moveToElement(element).click().perform();
        }
    }

    // 🔥 Método mejorado para hacer scroll y escribir texto con validación previa
    public static void scrollAndType(WebDriver driver, WebElement element, String text) {
        String xpath = getXPath(element);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

        for (int i = 0; i < 3; i++) {
            try {
                element = driver.findElement(By.xpath(xpath));

                wait.until(ExpectedConditions.visibilityOf(element));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);

                reintenta((JavascriptExecutor) driver, element, text, i);
                return;
            } catch (StaleElementReferenceException e) {
                LOGGER.info("🔄 Elemento Stale, reintentando intento {}", (i + 1));
            }
        }
        throw new NoSuchElementException("❌ No se pudo escribir después de 3 intentos.");
    }

    private static void reintenta(JavascriptExecutor driver, WebElement element, String text, int i) {
        try {
            element.clear();
            Thread.sleep(500);
            element.sendKeys(text);
            LOGGER.info("✅ Texto ingresado en intento {}", (i + 1));
        } catch (InvalidElementStateException e) {
            LOGGER.info("⚠️ No se puede escribir con `sendKeys()`, usando JavaScript.");
            driver.executeScript("arguments[0].value = arguments[1];", element, text);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // 🔥 Reestablece el estado de interrupción
            throw new NoSuchElementException("🚨 Hilo interrumpido durante la espera", e);
        }
    }

    public static void esperarYClick(WebDriver driver, WebElement element, int segundosDelay) {
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(segundosDelay))
                .pollingEvery(Duration.ofSeconds(1))
                .ignoring(NoSuchElementException.class)
                .ignoring(ElementClickInterceptedException.class);

        wait.until(driver1 -> {
            try {
                Thread.sleep(segundosDelay * 1000L);
                element.click();
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    public static void cambiarAFocoNuevaPestana(WebDriver driver) {
        String ventanaPrincipal = driver.getWindowHandle();
        Set<String> handles = driver.getWindowHandles();

        for (String ventana : handles) {
            if (!ventana.equals(ventanaPrincipal)) {
                driver.switchTo().window(ventana);
                break;
            }
        }
    }


}
