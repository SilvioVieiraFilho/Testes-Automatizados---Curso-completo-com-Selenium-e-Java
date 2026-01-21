package automatizado.page;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPO extends BasePO {

    @FindBy(id = "email")
    public WebElement inputemail;

    @FindBy(id = "senha")
    public WebElement inputsenha;

    @FindBy(id = "btn-entrar")
    public WebElement buttonEntrar;

    @FindBy(css = "form.form-login>div.alert>span")
    public WebElement spanMensagem;

    

    public LoginPO(WebDriver driver) {
        super(driver);

    }

    public String obterMensagem() {

        return spanMensagem.getText();

    }


    public void excecutarAcaodeLogar(String email, String senha) {

        escrever(inputemail, email);
        escrever(inputsenha, senha);
        buttonEntrar.click();

    }

    public String devolverTituloDaPagina(){

     return driver. getTitle();

    }

}
