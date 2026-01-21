package automatizado.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import automatizado.build.ProdutoBuilder;
import automatizado.page.ControleDeProdutoPO;

import automatizado.page.LoginPO;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ControleDeProdutoTest extends BaseTest {

    private static ControleDeProdutoPO ControleDeProdutoPage;
    private static LoginPO loginPage;

    @BeforeClass
    public static void preperarTestes() {

        loginPage = new LoginPO(driver);
        loginPage.excecutarAcaodeLogar("admin@admin.com", "admin@123");
        ControleDeProdutoPage = new ControleDeProdutoPO(driver);
        assertEquals(ControleDeProdutoPage.devolverTituloDaPagina(), "Controle de Produtos");

    }

    @Test
    public void TC001_deveAbrirModalParaCadastroAoClicarNoBotãoCriar() {
        ControleDeProdutoPage.buttonCriar.click();
        // TODO remover esse clique assim que o sistema for corrigido
        ControleDeProdutoPage.buttonCriar.click();
        String titulo = ControleDeProdutoPage.tituloDoModal.getText();

        assertEquals(titulo, "Produto");
        ControleDeProdutoPage.buttonSair.click();
        ControleDeProdutoPage.buttonSair.click();

    }

    @Test
    public void TC002_naoDeveSerPossivelCadastrarUmProdutoSemPreencherTodosOsCampos() {
        ControleDeProdutoPage.buttonCriar.click();
        ControleDeProdutoPage.buttonCriar.click();

      String mensagem = "Todos os campos são obrigatórios para o cadastro!";


    ProdutoBuilder produtobuilder = new ProdutoBuilder(ControleDeProdutoPage);
    
    




produtobuilder.adicionarCodigo("0001").adicionarNome("").
builder();


 assertEquals(ControleDeProdutoPage.spanMensagem.getText() , mensagem);

produtobuilder.adicionarNome("").adicionarQuantidade(15)
.builder();

 assertEquals(ControleDeProdutoPage.spanMensagem.getText(), "Todos os campos são obrigatórios para o cadastro!");

produtobuilder.adicionarQuantidade(null).adicionarValor(15.45).builder();

assertEquals(ControleDeProdutoPage.spanMensagem.getText(), "Todos os campos são obrigatórios para o cadastro!");

produtobuilder.adicionarValor(null).adicionarData("15/04/2022").builder();

assertEquals(ControleDeProdutoPage.spanMensagem.getText(), "Todos os campos são obrigatórios para o cadastro!");

produtobuilder.adicionarData("").adicionarValor(11.0).builder();

assertEquals(ControleDeProdutoPage.spanMensagem.getText(), "Todos os campos são obrigatórios para o cadastro!");








        
       
       


}

    @Test
    public void TC003_DeveSerPossivelCadastrarpreenchendotodoscamposobrigatorios() {

        ControleDeProdutoPage.buttonCriar.click();
        ControleDeProdutoPage.buttonCriar.click();

        ProdutoBuilder produtobuilder = new ProdutoBuilder(ControleDeProdutoPage);

        ControleDeProdutoPage.cadastrarProduto(produtobuilder);

        produtobuilder.builder();

        produtobuilder.adicionarNome("martelo")
                .adicionarQuantidade(15)
                .adicionarValor(50.40)
                .builder();

        produtobuilder.adicionarNome("tijolo")
                .adicionarQuantidade(15)
                .adicionarValor(15.8)
                .builder();

        String botao = ControleDeProdutoPage.buttonEditar.getText();

        assertEquals("Editar", botao);

    }

    @Test
public void TC004_Deveserpossivelasairdomodalsempreenchimento() {


ControleDeProdutoPage.buttonCriar.click();
ControleDeProdutoPage.buttonCriar.click();

ControleDeProdutoPage.buttonSair.click();
String buttoncriar = ControleDeProdutoPage.buttonCriar.getText();
assertEquals(buttoncriar,"Criar" );

}

@Test
public void TC005_Deveserpossivelasairdomodalcompreenchimento() {

ControleDeProdutoPage.buttonCriar.click();
ControleDeProdutoPage.buttonCriar.click();

ProdutoBuilder produtobuilder = new ProdutoBuilder(ControleDeProdutoPage);

produtobuilder.builder();

ControleDeProdutoPage.buttonSair.click();
String buttoncriar = ControleDeProdutoPage.buttonCriar.getText();
assertEquals(buttoncriar,"Criar" );

}

@Test
public void TC006_DeveserpossivelfecharomodalapertandonoX(){

ControleDeProdutoPage.buttonCriar.click();
ControleDeProdutoPage.buttonCriar.click();

ControleDeProdutoPage.botaoFecharModal.click();
String buttoncriar = ControleDeProdutoPage.buttonCriar.getText();
assertEquals(buttoncriar,"Criar" );



}


}