package automatizado.page;
import automatizado.build.ProdutoBuilder;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class ControleDeProdutoPO extends BasePO {

    public ControleDeProdutoPO(WebDriver driver) {
        super(driver);
      
    }


    @FindBy(id = "btn-adicionar")
    public WebElement buttonCriar;

  @FindBy(css = "ul>li>a.nav-link")
    public WebElement linkVoltar;

     @FindBy(css = "div.modal-header>h4")
    public WebElement tituloDoModal;

    @FindBy(id = "codigo")
    public WebElement inputCodigo;

    @FindBy(id = "nome")
    public WebElement inputNome;

    @FindBy(id = "quantidade")
    public WebElement inputQuantidade;

    @FindBy(id = "valor")
    public WebElement inputValor;

    @FindBy(id = "data")
    public WebElement inpuData;

    @FindBy(id = "btn-salvar")
    public WebElement buttonSalvar;

     @FindBy(id = "btn-sair")
    public WebElement buttonSair;

     @FindBy(xpath = "//button[normalize-space()='Editar']")
public WebElement buttonEditar;

@FindBy(xpath = "//button[normalize-space()='Excluir']")
public WebElement buttonExcluir;

    @FindBy(id = "mensagem")
    public WebElement spanMensagem;

  @FindBy(css = "button.close[data-dismiss='modal']")
  public WebElement botaoFecharModal;



public String devolverTituloDaPagina(){

     return driver. getTitle();

    }

    public void cadastrarProduto(String codigo, String nome, Integer quantidade, Double valor, String data){
        escrever(inputCodigo, codigo);
        escrever(inputNome, nome);
        escrever(inputQuantidade, quantidade.toString());
        escrever(inputValor, valor.toString());
        escrever(inputCodigo, data);

        buttonSalvar.click();

    }

     public void cadastrarProduto(ProdutoBuilder produtobuilder){
   
        produtobuilder.builder();
    }

}
 
