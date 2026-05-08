package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BaseTest;

public class AsignarSolicGrupo {

    private WebDriver driver;

    public AsignarSolicGrupo() {
        this.driver = utils.BaseTest.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//label[normalize-space(text())='Asignar Solicitud Grupo Económico']")
    private WebElement pantallaAsignarSolicGrupo;

    @FindBy(xpath = "//input[@id='combo-8558cfb9-954a-435a-8b9c-c73e1039e9fe']")
    private WebElement desplegarAsignarUsuarios;

    @FindBy(xpath = "//li[@id='opt-7804']")
    private WebElement usuarioGabriela;

    @FindBy(xpath = "//*[@id='formButton1']")
    private WebElement botonSiguiente;


    public boolean verificarPantallaAsignarSolic() {
        return BaseTest.isElementPresent(pantallaAsignarSolicGrupo);
    }

    public void asignarSolicitudUsuario() {
        BaseTest.scrollAndClick(driver, desplegarAsignarUsuarios);
        BaseTest.scrollAndClick(driver, usuarioGabriela);
        BaseTest.scrollAndClick(driver, botonSiguiente);
    }

}
