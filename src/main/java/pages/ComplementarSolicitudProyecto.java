package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BaseTest;

public class ComplementarSolicitudProyecto {

    private WebDriver driver;

    public ComplementarSolicitudProyecto() {
        this.driver = utils.BaseTest.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//label[normalize-space(text())='Complementar Solicitud Proyecto']")
    private WebElement pantallaComplementarSolicitud;

    // Seleccionables del modulo Informacion Basica Detallada

    @FindBy(xpath = "//a[@title='Información Básica Detallada']")
    private WebElement infoBasicaDetallada;

    // Seleccionables de la pestana Informacion basica detallada

    @FindBy(xpath = "//input[@id='combo-c96b81c4-21aa-4a1c-9a2d-9405f8d179ca']")
    private WebElement bancaAtiende;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[1]/div[1]/div/div/div/div[1]/div/div[1]/label")
    private WebElement familiarVinculadoSi;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[1]/div[1]/div/div/div/div[1]/div/div[2]/label")
    private WebElement familiarVinculadoNo;

    @FindBy(xpath = "//input[@id='combo-02858322-2cb3-49cb-87bd-ff26bef63552']")
    private WebElement parentesco;

    @FindBy(xpath = "//input[@aria-labelledby='label-eb0ce244-cff1-4818-91da-5806242a0722']")
    private WebElement nombreFamiliar;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[2]/div[1]/div/div/div/div[1]/div[3]/div[1]/label")
    private WebElement empleadoSi;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[2]/div[1]/div/div/div/div[1]/div/div[2]/label")
    private WebElement empleadoNo;

    @FindBy(xpath = "//input[@id='combo-e9197310-275d-41b8-9eb3-18d0f3760a70']")
    private WebElement categEmple;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[3]/div/div/div[1]/div[3]/div[1]/label")
    private WebElement vigiladoSuperSi;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[3]/div/div/div[1]/div[3]/div[2]/label")
    private WebElement vigiladoSuperNo;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[4]/div[1]/div/div/div/div[1]/div[3]/div[1]/label")
    private WebElement aplicaCadenaValorSi;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[4]/div[1]/div/div/div/div[1]/div[3]/div[2]/label")
    private WebElement aplicaCadenaValorNo;

    @FindBy(xpath = "//input[@type='button' and @value='Cadena de valor']")
    private WebElement cadenaValor;

    @FindBy(xpath = "//a[normalize-space()='Cadena de Valor']")
    private WebElement campoCadenaValor;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[5]/div[1]/div[1]/div/div/div[1]/div[3]/div[1]/label")
    private WebElement declaraIvaSi;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[5]/div[1]/div[1]/div/div/div[1]/div[3]/div[2]/label")
    private WebElement declaraIvaNo;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[5]/div[1]/div[2]/div/div/div[1]/div[3]/div[1]/label")
    private WebElement financiaContratoSi;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[5]/div[1]/div[2]/div/div/div[1]/div[3]/div[2]/label")
    private WebElement financiaContratoNo;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[5]/div[1]/div[5]/div/div/div[1]/div[3]/div[1]/label")
    private WebElement reestructuracionSi;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[5]/div[1]/div[5]/div/div/div[1]/div[3]/div[2]/label")
    private WebElement reestructuracionNo;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[5]/div[1]/div[6]/div/div/div[1]/div[3]/div[1]/label")
    private WebElement garantiasSi;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[5]/div[1]/div[6]/div/div/div[1]/div[3]/div[2]/label")
    private WebElement garantiasNo;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[5]/div[2]/div[1]/div/div/div[1]/div[3]/div[1]/label")
    private WebElement requierePazYSalvoSi;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[5]/div[2]/div[1]/div/div/div[1]/div[3]/div[2]/label")
    private WebElement requierePazYSalvoNo;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[5]/div[2]/div[2]/div/div/div[1]/div[3]/div[1]/label")
    private WebElement finagroSi;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[5]/div[2]/div[2]/div/div/div[1]/div[3]/div[2]/label")
    private WebElement finagroNo;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[5]/div[2]/div[3]/div/div/div[1]/div[3]/div[1]/label")
    private WebElement relevanteSi;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[5]/div[2]/div[3]/div/div/div[1]/div[3]/div[2]/label")
    private WebElement relevanteNo;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[5]/div[2]/div[6]/div/div/div[1]/div[3]/div[1]/label")
    private WebElement solicitudesMenores500Si;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-13f42586-4d68-4a83-95e3-bb0336fa0067']/div[4]/div/div/div/div/div[5]/div[2]/div[6]/div/div/div[1]/div[3]/div[2]/label")
    private WebElement solicitudesMenores500No;

    @FindBy(xpath = "//input[@type='text' and contains(@class, 'ui-bizagi-render-numeric')]")
    private WebElement ratingFinanciero;

    @FindBy(xpath = "//input[@aria-labelledby='label-436d9ee0-b35d-42d0-be32-9cab098edf74']")
    private WebElement periodoCifrasFiscales;

    @FindBy(xpath = "//input[@aria-labelledby='label-b0d47169-1727-4b61-9e48-59eeb3c2f3c3']")
    private WebElement periodoCifrasFiscalesCasaMatriz;

    @FindBy(xpath = "//input[@id='combo-f6e51c48-8321-4419-bfaf-402f94baaf06']")
    private WebElement despliegaPresentaNiif;

    // Opciones de la lista desplegable Presenta NIIF

    @FindBy(xpath = "//li[@id='opt-1']")
    private WebElement presentaNiifG1;

    @FindBy(xpath = "//li[@id='opt-2']")
    private WebElement presentaNiifG2;

    @FindBy(xpath = "//li[@id='opt-903']")
    private WebElement noAplica;

    @FindBy(xpath = "//a[@title='Información Relacionados']")
    private WebElement infoRelacionados;

    @FindBy(xpath = "//a[@title='Grupo Económico']")
    private WebElement grupoEconomico;

    // Seleccionables Grupo economico

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-227c588e-889e-418c-8cdf-0cb58102f7c4']/div[3]/div[1]/div/div/div[1]/div[3]/div[1]/label")
    private WebElement revisionGrupoEconomicoSi;

    @FindBy(xpath = "//*[@id='ui-bizagi-tab-227c588e-889e-418c-8cdf-0cb58102f7c4']/div[3]/div[1]/div/div/div[1]/div[3]/div[2]/label")
    private WebElement revisionGrupoEconomicoNo;

    @FindBy(xpath = "//a[@title='Histórico de Observaciones']")
    private WebElement historicoObservaciones;

    // Modulo Duenos de Negocio

    @FindBy(xpath = "//*[@id='M_Solicitud_kmSolicitante_xDuenosNegocio']/div/div[2]/div[1]/table/tbody/tr[1]/td[9]/div/div/span/div/label")
    private WebElement seleccionDuenoNegocioUno;

    @FindBy(xpath = "//*[@id='M_Solicitud_kmSolicitante_xDuenosNegocio']/div/div[2]/div[1]/table/tbody/tr[2]/td[9]/div/div/span/div/label")
    private WebElement seleccionDuenoNegocioDos;

    @FindBy(xpath = "//div[@class='ui-checkbox']/label[contains(@class, 'ui-checkbox-state-checked')]")
    private WebElement validacionCheckDueno;

    // Modulo Gestion Realizada

    @FindBy(xpath = "//input[@id='combo-25908ceb-4a80-49c7-b0f1-09b6c981ab6e']")
    private WebElement desplegarAccionSeguir;

    @FindBy(xpath = "//li[@id='opt-1']")
    private WebElement continuarSolicitud;

    @FindBy(xpath = "//li[@id='opt-2']")
    private WebElement desistir;

    @FindBy(xpath = "//input[@id='combo-b0a9218b-b2b9-4af6-8468-e69fb389c7a3']")
    private WebElement desplegarDetalleCausal;

    @FindBy(xpath = "//li[@id='opt-983']")
    private WebElement detalleCausalDevolucionAnalista;

    @FindBy(xpath = "//li[@id='opt-3']")
    private WebElement consultarDetallada;

    @FindBy(xpath = "//li[@id='opt-15']")
    private WebElement consultarBasicaMiembrosGrupo;

    @FindBy(xpath = "//textarea[@class='ui-bizagi-render-text-extended']")
    private WebElement observaciones;

    @FindBy(xpath = "//input[@id='formButton1']")
    private WebElement siguiente;

    @FindBy(xpath = "//label[normalize-space()='INDUSTRIES ACME SAS']")
    private WebElement campoNombre;

    @FindBy(xpath = "//li[input[@id='indexSubprocess' and @value='4']]//span[@class='name' and contains(text(), 'WS_Consulta Detallada Involucrado')]")
    private WebElement reEjecucionDetallada;

    @FindBy(xpath = "//li[input[@id='indexSubprocess' and @value='6']]//span[@class='name' and contains(text(), 'WS_Consulta Info Basica Involucrado')]")
    private WebElement reEjecucionBasica;

    @FindBy(xpath = "//h3/a[text()='Representantes Legales']")
    private WebElement seccionRepresentante;

    @FindBy(xpath = "//h3/a[text()='Accionistas']")
    private WebElement seccionAccionistas;

    @FindBy(xpath = "//h3/a[text()='Junta Directiva']")
    private WebElement seccionJunta;

    @FindBy(xpath = "//h3/a[text()='Otros Relacionados']")
    private WebElement seccionOtrosRelacionados;

    // agregar un relacionado manualmente

    @FindBy(xpath = "//li[@data-action='add' and @title='Adicionar Otros Relacionados Capturados Manualmente']")
    private WebElement agregarOtroRelacionado;

    @FindBy(xpath = "//h3[contains(., 'Otros Relacionados Capturados Manualmente')]//span[contains(@class, 'ui-state-expand')]")
    private WebElement desplegarSeccion;

    @FindBy(xpath = "//li[@title='Editar Otros Relacionados Capturados Manualmente']")
    private WebElement editarOtroRelacionado;

    @FindBy(xpath = "//li[@title='Eliminar Otros Relacionados Capturados Manualmente']")
    private WebElement eliminarOtroRelacionado;

    @FindBy(xpath = "//input[@id='combo-0514fd56-f736-4050-b053-92dc64c31f83']")
    private WebElement desplegarTipoRelacion;

    @FindBy(xpath = "//li[@id='opt-1207']")
    private WebElement selecAccionista;

    @FindBy(xpath = "//li[@id='opt-1204']")
    private WebElement selecContador;

    @FindBy(xpath = "//input[@id='combo-ad329a1c-7b26-4e7b-869b-be65181d7a84']")
    private WebElement desplegarTipoId;

    @FindBy(xpath = "//li[@id='opt-1']")
    private WebElement tipoCedula;

    @FindBy(xpath = "//li[@id='opt-7']")
    private WebElement tipoNit;

    @FindBy(xpath = "//input[@maxlength='20']")
    private WebElement numeroId;

    @FindBy(xpath = "//input[@aria-labelledby='label-1ee462b2-acd9-478c-be3a-6f2238297028']")
    private WebElement ingresarNombre;

    @FindBy(xpath = "//input[@aria-labelledby='label-c01692f4-6237-42c9-9a42-258061e8cdf3']")
    private WebElement ingresarApellido;

    @FindBy(xpath = "//input[@aria-labelledby='label-d951f8e7-acd5-48f8-9a70-9dc747820177']")
    private WebElement ingresarRazonSocial;

    @FindBy(xpath = "//button[span[text()='Guardar']]")
    private WebElement botonGuardar;

    //@FindBy(xpath = "//tr[td/div[contains(text(),'7587')]]")
    @FindBy(xpath = "//tr[td/div/div/div/label[contains(text(),'7587')]]")
    private WebElement agregadoUno;

    @FindBy(xpath = "//tr[td/div[contains(text(),'7588')]]")
    private WebElement agregadoDos;

    @FindBy(xpath = "//button[span[text()='Aceptar']]")
    private WebElement confirmarEliminacion;

    @FindBy(xpath = "//a[contains(@class, 'ui-dialog-titlebar-close')]")
    private WebElement cerrarEdicion;

    @FindBy(xpath = "//a[@title='Informacion Proyecto Crediticio en Firme']")
    private WebElement tabInfoFirme;

    @FindBy(xpath = "//i[@title='Ver Consulta Gráfica']")
    private WebElement consultaGrafica;

    @FindBy(xpath = "//label[@class='readonly-control' and text()='LISTAS RESTRICTIVAS NO SUBSANABLES']")
    private WebElement listasRestrictivasNoSubsanables;

    public void solicitudCaminoFeliz(String rating, String cifrasFiscales, String cifrasFiscalesCasaMatriz,
                                     String observacion) {

        informacionAdicional(rating, cifrasFiscales, cifrasFiscalesCasaMatriz);

        BaseTest.scrollAndClick(driver, seleccionDuenoNegocioUno);

        BaseTest.scrollAndClick(driver, grupoEconomico);
        BaseTest.scrollAndClick(driver, revisionGrupoEconomicoNo);

        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, continuarSolicitud);
        BaseTest.scrollAndType(driver, observaciones, observacion);

        BaseTest.scrollAndClick(driver, siguiente);
    }

    public void solicitudCaminoFelizGrupo(String rating, String cifrasFiscales, String cifrasFiscalesCasaMatriz,
                                          String observacion) {

        informacionAdicional(rating, cifrasFiscales, cifrasFiscalesCasaMatriz);

        BaseTest.scrollAndClick(driver, seleccionDuenoNegocioUno);

        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, continuarSolicitud);
        BaseTest.scrollAndType(driver, observaciones, observacion);

        BaseTest.scrollAndClick(driver, siguiente);
    }

    public void informacionAdicional(String rating, String cifrasFiscales, String cifrasFiscalesCasaMatriz) {
        informacionAdicionalDif();

        BaseTest.scrollAndType(driver, ratingFinanciero, rating);
        BaseTest.scrollAndType(driver, periodoCifrasFiscales, cifrasFiscales);
        BaseTest.scrollAndType(driver, periodoCifrasFiscalesCasaMatriz, cifrasFiscalesCasaMatriz);

        BaseTest.scrollAndClick(driver, despliegaPresentaNiif);
        BaseTest.scrollAndClick(driver, presentaNiifG2);
    }

    public void abrirTabinfoFirme() {
        BaseTest.scrollAndClick(driver, tabInfoFirme);
    }

    public void informacionAdicionalDif() {
        BaseTest.scrollAndClick(driver, familiarVinculadoNo);
        BaseTest.scrollAndClick(driver, empleadoNo);
        BaseTest.scrollAndClick(driver, vigiladoSuperNo);
        BaseTest.scrollAndClick(driver, aplicaCadenaValorNo);
        BaseTest.scrollAndClick(driver, declaraIvaSi);
        BaseTest.scrollAndClick(driver, financiaContratoSi);
        BaseTest.scrollAndClick(driver, reestructuracionNo);
        BaseTest.scrollAndClick(driver, garantiasNo);
        BaseTest.scrollAndClick(driver, requierePazYSalvoNo);
        BaseTest.scrollAndClick(driver, finagroSi);
        BaseTest.scrollAndClick(driver, relevanteNo);
        BaseTest.scrollAndClick(driver, solicitudesMenores500No);
    }

    public void desistirSolicitud() {
        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, desistir);
        BaseTest.scrollAndClick(driver, desplegarDetalleCausal);
        BaseTest.scrollAndClick(driver, detalleCausalDevolucionAnalista);
    }

    public boolean validaCampoDetalleCausal() {
        return BaseTest.isElementPresent(desplegarDetalleCausal);
    }

    public boolean validaDesistimientoListasNoSub() {
        return BaseTest.isElementPresent(listasRestrictivasNoSubsanables);
    }

    public void accionSeguirDetallada(String rating, String cifrasFiscales, String cifrasFiscalesCasaMatriz,
                                      String observacion) {

        informacionAdicional(rating, cifrasFiscales, cifrasFiscalesCasaMatriz);

        BaseTest.scrollAndClick(driver, seleccionDuenoNegocioUno);

        BaseTest.scrollAndClick(driver, grupoEconomico);
        BaseTest.scrollAndClick(driver, revisionGrupoEconomicoNo);

        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, consultarDetallada);
        BaseTest.scrollAndType(driver, observaciones, observacion);

        BaseTest.scrollAndClick(driver, siguiente);
    }

    public boolean cambioNombreDetallada() {
        return BaseTest.isElementPresent(campoNombre);
    }

    public void accionSeguirBasica(String rating, String cifrasFiscales, String cifrasFiscalesCasaMatriz,
                                   String observacion) {

        informacionAdicional(rating, cifrasFiscales, cifrasFiscalesCasaMatriz);

        BaseTest.scrollAndClick(driver, seleccionDuenoNegocioUno);

        BaseTest.scrollAndClick(driver, grupoEconomico);
        BaseTest.scrollAndClick(driver, revisionGrupoEconomicoNo);

        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, consultarBasicaMiembrosGrupo);
        BaseTest.scrollAndType(driver, observaciones, observacion);

        BaseTest.scrollAndClick(driver, siguiente);
    }

    public void camposCadenaValor() {
        BaseTest.scrollAndClick(driver, aplicaCadenaValorSi);
        BaseTest.scrollAndClick(driver, cadenaValor);
    }

    public boolean verificarModalCadena() {
        return BaseTest.isElementPresent(campoCadenaValor);
    }

    public boolean verificarBancaAtiende() {
        return BaseTest.isElementPresent(bancaAtiende);
    }

    public boolean verificarSeleccionDueno() {
        return BaseTest.isElementPresent(validacionCheckDueno);
    }

    public boolean verificarReEjecucionDetallada() {
        return BaseTest.isElementPresent(reEjecucionDetallada);
    }

    public boolean verificarReEjecucionBasica() {
        return BaseTest.isElementPresent(reEjecucionBasica);
    }

    public void seleccionarDuenoNegocio() {
        BaseTest.scrollAndClick(driver, seleccionDuenoNegocioUno);
        BaseTest.scrollAndClick(driver, seleccionDuenoNegocioDos);
    }

    public void seleccionarRelacionados(String rating, String cifrasFiscales, String cifrasFiscalesCasaMatriz,
                                        String observacion) {
        BaseTest.scrollAndClick(driver, despliegaPresentaNiif);
        BaseTest.scrollAndClick(driver, presentaNiifG2);
        BaseTest.scrollAndType(driver, periodoCifrasFiscalesCasaMatriz, cifrasFiscalesCasaMatriz);
        BaseTest.scrollAndType(driver, ratingFinanciero, rating);
        BaseTest.scrollAndType(driver, periodoCifrasFiscales, cifrasFiscales);
        informacionAdicionalDif();

        BaseTest.scrollAndClick(driver, seleccionDuenoNegocioUno);

        BaseTest.scrollAndClick(driver, observaciones);

        BaseTest.scrollAndClick(driver, grupoEconomico);
        BaseTest.scrollAndClick(driver, revisionGrupoEconomicoNo);
        BaseTest.scrollAndClick(driver, desplegarAccionSeguir);
        BaseTest.scrollAndClick(driver, consultarDetallada);
        BaseTest.scrollAndType(driver, observaciones, observacion);
        BaseTest.scrollAndClick(driver, infoRelacionados);
        BaseTest.scrollAndClick(driver, seccionOtrosRelacionados);
    }

    public void seleccionarRevisionGrupo(String rating, String cifrasFiscales, String cifrasFiscalesCasaMatriz,
                                         String observacion) {
        BaseTest.scrollAndClick(driver, despliegaPresentaNiif);
        BaseTest.scrollAndClick(driver, presentaNiifG2);
        BaseTest.scrollAndType(driver, periodoCifrasFiscalesCasaMatriz, cifrasFiscalesCasaMatriz);
        BaseTest.scrollAndType(driver, ratingFinanciero, rating);
        BaseTest.scrollAndType(driver, periodoCifrasFiscales, cifrasFiscales);
        informacionAdicionalDif();

        BaseTest.scrollAndClick(driver, seleccionDuenoNegocioUno);

        BaseTest.scrollAndType(driver, observaciones, observacion);

        BaseTest.scrollAndClick(driver, grupoEconomico);
    }

    public boolean verificarRevisionGrupoEconomicoSi() {
        return BaseTest.isElementPresent(revisionGrupoEconomicoSi);
    }

    public boolean verificarRevisionGrupoEconomicoNo() {
        return BaseTest.isElementPresent(revisionGrupoEconomicoNo);
    }

    public boolean verificarSeccionRepresentante() {
        return BaseTest.isElementPresent(seccionRepresentante);
    }

    public boolean verificarSeccionAccionistas() {
        return BaseTest.isElementPresent(seccionAccionistas);
    }

    public boolean verificarSeccionJunta() {
        return BaseTest.isElementPresent(seccionJunta);
    }

    public boolean verificarSeccionOtrosRelacionados() {
        return BaseTest.isElementPresent(seccionOtrosRelacionados);
    }

    public void agregarRelacionadoNatural(String idCedula, String nombreCc, String apellidoCc) {

        BaseTest.scrollAndClick(driver, infoRelacionados);
        BaseTest.scrollAndClick(driver, grupoEconomico);
        BaseTest.scrollAndClick(driver, infoRelacionados);
        BaseTest.scrollAndClick(driver, agregarOtroRelacionado);

        BaseTest.scrollAndClick(driver, desplegarTipoRelacion);
        BaseTest.scrollAndClick(driver, selecAccionista);
        BaseTest.scrollAndClick(driver, desplegarTipoId);
        BaseTest.scrollAndClick(driver, tipoCedula);
        BaseTest.scrollAndType(driver, numeroId, idCedula);
        BaseTest.scrollAndType(driver, ingresarNombre, nombreCc);
        BaseTest.scrollAndType(driver, ingresarApellido, apellidoCc);
        BaseTest.scrollAndClick(driver, botonGuardar);
    }

    public void agregarRelacionadoJuridico(String idNit, String razonNit) {

        BaseTest.scrollAndClick(driver, infoRelacionados);
        BaseTest.scrollAndClick(driver, agregarOtroRelacionado);
        BaseTest.scrollAndClick(driver, desplegarTipoRelacion);
        BaseTest.scrollAndClick(driver, selecContador);
        BaseTest.scrollAndClick(driver, desplegarTipoId);
        BaseTest.scrollAndClick(driver, tipoNit);
        BaseTest.scrollAndType(driver, numeroId, idNit);
        BaseTest.scrollAndType(driver, ingresarRazonSocial, razonNit);
        BaseTest.scrollAndClick(driver, botonGuardar);
    }

    public boolean verificarRelacionadoUno() {
        return BaseTest.isElementPresent(agregadoUno);
    }

    public boolean verificarRelacionadoDos() {
        return BaseTest.isElementPresent(agregadoDos);
    }

    public boolean validapantallaComplementarSolicitud() {
        return BaseTest.isElementPresent(pantallaComplementarSolicitud);
    }

    public void consultaGrafica() {

        BaseTest.scrollAndClick(driver, consultaGrafica);
    }
}
