package automatizado.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import automatizado.page.GooglePO;
import automatizado.page.LoginPO;



@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class LoginTeste extends BaseTest{

    private static LoginPO loginPage;

 @BeforeClass
    public static void preperarTestes(){
       loginPage = new LoginPO(driver); 
    }



    

    @Test
    public void TC001_naoDevelogarNoSistemaComEmaileSenhavazios(){

        loginPage.excecutarAcaodeLogar("", "");

       String mensagem = loginPage.obterMensagem(); 

       assertEquals(mensagem,"Informe usuário e senha, os campos não podem ser brancos.");

  
    }


@Test
    public void TC002_naoDevelogarNoSistemaComEmailincorretoeSenhavazia(){

        loginPage.excecutarAcaodeLogar("teste","" );

       String mensagem = loginPage.obterMensagem(); 

       assertEquals(mensagem,"Informe usuário e senha, os campos não podem ser brancos.");

    
}

@Test
    public void TC003_naoDevelogarNoSistemaComEmailvazioESenhaincorreto(){

        loginPage.excecutarAcaodeLogar("","teste");
       String mensagem = loginPage.obterMensagem(); 

       assertEquals(mensagem,"Informe usuário e senha, os campos não podem ser brancos.");

    
}

@Test
    public void TC004_naoDevelogarNoSistemaComEmailincorretoESenhaincorreto(){

        loginPage.excecutarAcaodeLogar("teste","teste");
       String mensagem = loginPage.obterMensagem(); 

       assertEquals(mensagem,"E-mail ou senha inválidos");




}

@Test
    public void TC005_naoDevelogarNoSistemaComEmailcorretoESenhaincorreta(){

        loginPage.excecutarAcaodeLogar("admin@admin.com","teste");
       String mensagem = loginPage.obterMensagem(); 

       assertEquals(mensagem,"E-mail ou senha inválidos");




}

@Test
    public void TC006_naoDevelogarNoSistemaComEmailincorretoESenhacorreta(){

        loginPage.excecutarAcaodeLogar("Aadmin@admin.com","admin@123");
       String mensagem = loginPage.obterMensagem(); 

       assertEquals(mensagem,"E-mail ou senha inválidos");


}


@Test
    public void TC007_develogarNoSistemaComEmailcorretoEESenhacorreta(){

        loginPage.excecutarAcaodeLogar("admin@admin.com","admin@123");
     

       assertEquals(loginPage.devolverTituloDaPagina(),"Controle de Produtos");


}










}