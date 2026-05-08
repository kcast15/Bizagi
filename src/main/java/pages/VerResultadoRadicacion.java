package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BaseTest;

public class VerResultadoRadicacion {

    private WebDriver driver;

    public VerResultadoRadicacion() {
        this.driver = utils.BaseTest.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//label[normalize-space(text())='Ver Resultado Radicación']")
    private WebElement pantallaResultadoRadicacion;

    @FindBy(xpath = "//label[normalize-space(text())='Verificar Documentos Generales']")
    private WebElement pantallaVerificarDocumentos;

    @FindBy(xpath = "//*[@id='ui-bizagi-wp-project-case-state-wrapper']/h3/i[2]")
    private WebElement consultaGrafica;

    @FindBy(xpath = "//div[@id='bz-gq-select-item']//input[@class='biz-wp-combo-input']")
    private WebElement desplegarActividadesActuales;

    @FindBy(xpath = "//li[normalize-space(text())='Ver Resultado Radicación']")
    private WebElement opcionVerResultadoRadicacion;

    @FindBy(xpath = "//div[@class='processviewer-hotspot-label' and contains(text(), 'Verificar Politicas Internas')]/preceding-sibling::span[@class='bz-gq-subcases-icon']")
    private WebElement validacionParticipantesConsultadosEnPoliticas;

    @FindBy(xpath = "//label[normalize-space(text())='LISTAS RESTRICTIVAS NO SUBSANABLES']")
    private WebElement desistimientoPoliticasNoSubsanables;

    @FindBy(xpath = "//input[@id='combo-2c252d4e-4a75-4c96-af84-d897b0732b9b']")
    private WebElement desplegarAccionSeguir;

    @FindBy(xpath = "//li[@id='opt-2']")
    private WebElement desistir;

    @FindBy(xpath = "//input[@id='combo-717a888c-7c2a-4225-973e-f3f9a2a87db1']")
    private WebElement detalleCausal;

    @FindBy(xpath = "//li[@id='opt-983']")
    private WebElement devolveranalista;

    @FindBy(xpath = "//li[@id='opt-4']")
    private WebElement gestionarCodeudores;

    @FindBy(xpath = "//li[@id='opt-1']")
    private WebElement continuarSolicitud;

    @FindBy(xpath = "//textarea[@aria-labelledby='label-2305d82c-982c-4e44-9e40-d063fdc504b7']")
    private WebElement observaciones;

    @FindBy(xpath = "//input[@id='formButton1']")
    private WebElement siguiente;

    public boolean verificarPantallaResultadoRadicacion() {
        return BaseTest.isElementPresent(pantallaResultadoRadicacion);
    }

    public boolean verificarPantallaVerificarDocumentos() {
        return BaseTest.isElementPresent(pantallaVerificarDocumentos);
    }

    public boolean verificarPantallaDesistimientoPoliticasNoSubsanables() {
        return BaseTest.isElementPresent(desistimientoPoliticasNoSubsanables);
    }

    public boolean verificarParticipantesConsultadosEnPoliticas() {
        return BaseTest.isElementPresent(validacionParticipantesConsultadosEnPoliticas);
    }

    public void verConsultaGrafica() {
        BaseTest.scrollAndClick(driver, consultaGrafica);
        BaseTest.scrollAndClick(driver, desplegarActividadesActuales);
        BaseTest.scrollAndClick(driver, opcionVerResultadoRadicacion);
    }

    public void desistirSolicitud(String observacion) {
        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, desistir);
        BaseTest.scrollAndClick(driver, detalleCausal);
        BaseTest.scrollAndClick(driver, devolveranalista);
        BaseTest.scrollAndType(driver, observaciones, observacion);
        BaseTest.scrollAndClick(driver, siguiente);
    }

    public void gestionarCodeudores(String observacion) {
        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, gestionarCodeudores);
        BaseTest.scrollAndType(driver, observaciones, observacion);
        BaseTest.scrollAndClick(driver, siguiente);
    }

    public void continuarSolicitud(String observacion) {
        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, continuarSolicitud);
        BaseTest.scrollAndType(driver, observaciones, observacion);
        BaseTest.scrollAndClick(driver, siguiente);
    }


}
