package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class CadenaValor {

    private WebDriver driver;

    public CadenaValor() {
        this.driver = utils.BaseTest.getDriver();
        PageFactory.initElements(driver, this);
    }

    //Valores cadena de valor

    @FindBy(xpath = "//a[normalize-space()='Cadena de Valor']")
    private WebElement campoCadenaValor;

    @FindBy(xpath = "//a[normalize-space()='Descripción del Negocio']")
    private WebElement descripcionNegocio;

    @FindBy(xpath = "//a[normalize-space()='¿Que Vende el Cliente? (Lineas de Negocio o productos)']")
    private WebElement queVendeElCliente;

    @FindBy(xpath = "//a[normalize-space()='Principales Clientes']")
    private WebElement principalesClientes;

    @FindBy(xpath = "//li[@data-action='add' and @title='Adicionar Principales Clientes']")
    private WebElement agregarClientes;

    @FindBy(xpath = "//*[@id='kmVariablesCuantitativas_xPrincipalesClientes']/div/div[2]/div[1]/table/tbody/tr/td[2]/div/div/span/div/div")
    private WebElement eliminarLineaCliente;

    @FindBy(xpath = "//*[@id='kmVariablesCuantitativas_xPrincipalesClientes']/div/div[2]/div[3]/table/tbody/tr/th[1]/div/div/ul/li[3]")
    private WebElement cancelarCliente;

    @FindBy(xpath = "//*[@id='kmVariablesCuantitativas_xPrincipalesClientes']/div/div[2]/div[3]/table/tbody/tr/th[1]/div/div/ul/li[4]")
    private WebElement guardarCliente;

    @FindBy(xpath = "//*[@id='kmVariablesCuantitativas_xPrincipalesClientes']/div/div[2]/div[3]/table/tbody/tr/th[1]/div/div/ul/li[2]")
    private WebElement eliminarCliente;

    @FindBy(xpath = "//*[@id='kmVariablesCuantitativas_xPrincipalesClientes']/div/div[2]/div[1]/table/tbody/tr/td[2]")
    private WebElement seleccionCliente;

    @FindBy(xpath = "/html/body/div[7]/div[3]/div/button[1]/span")
    private WebElement aceptarEliminarCliente;

    @FindBy(xpath = "//a[normalize-space()='Principales Proveedores ¿Como compra los insumos?']")
    private WebElement principalesProveedores;

    @FindBy(xpath = "//*[@id='kmVariablesCuantitativas_xPrincipalesProveedores']/div/div[2]/div[3]/table/tbody/tr/th[1]/div/div/ul/li[1]")
    private WebElement agregarProveedor;

    @FindBy(xpath = "//*[@id='kmVariablesCuantitativas_xPrincipalesProveedores']/div/div[2]/div[1]/table/tbody/tr/td[2]/div/div/span/div/div")
    private WebElement eliminarLineaProveedor;

    @FindBy(xpath = "//*[@id='kmVariablesCuantitativas_xPrincipalesProveedores']/div/div[2]/div[3]/table/tbody/tr/th[1]/div/div/ul/li[3]")
    private WebElement cancelarProveedor;

    @FindBy(xpath = "//*[@id='kmVariablesCuantitativas_xPrincipalesProveedores']/div/div[2]/div[3]/table/tbody/tr/th[1]/div/div/ul/li[4]")
    private WebElement guardarProveedor;

    @FindBy(xpath = "//*[@id='kmVariablesCuantitativas_xPrincipalesProveedores']/div/div[2]/div[3]/table/tbody/tr/th[1]/div/div/ul/li[2]")
    private WebElement eliminarProveedor;

    @FindBy(xpath = "//*[@id='kmVariablesCuantitativas_xPrincipalesProveedores']/div/div[2]/div[1]/table/tbody/tr/td[2]")
    private WebElement seleccionProveedor;

    @FindBy(xpath = "/html/body/div[7]/div[3]/div/button[1]/span")
    private WebElement aceptarProveedor;

    @FindBy(xpath = "//a[normalize-space()='De acuerdo con la vista comercial y lo comentado por el cliente cuales son las razones en la variación de la siguientes cuentas']")
    private WebElement visitaComercial;

    @FindBy(xpath = "//a[normalize-space()='Proyecciones y expectativas de crecimiento del cliente']")
    private WebElement proyeccion;

    @FindBy(xpath = "Necesidades del cliente que aportan al domiciliio PYME']")
    private WebElement necesidades;

    @FindBy(xpath = "//a[normalize-space()='Acciones a reaiizar con el cliente según prospectación y conocmiento']")
    private WebElement acciones;

    @FindBy(xpath = "//a[normalize-space()='Exclusivo para cliente nuevo']")
    private WebElement exclusivo;
}
