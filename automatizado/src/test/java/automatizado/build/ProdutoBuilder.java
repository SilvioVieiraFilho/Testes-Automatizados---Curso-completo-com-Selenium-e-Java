package automatizado.build;

import org.openqa.selenium.WebDriver;

import automatizado.page.ControleDeProdutoPO;

public class ProdutoBuilder{
private String codigo = "0001";
private String nome = "Produto padrão"; 
private Integer quantidade = 1;
private Double valor = 1.0;
private String data = "19/11/2026";


private ControleDeProdutoPO ControleDeProdutoPO;

public ProdutoBuilder (ControleDeProdutoPO controleDeProdutoPO){

    this.ControleDeProdutoPO = controleDeProdutoPO;
}

public ProdutoBuilder adicionarCodigo(String codigo){

this.codigo = codigo;

return this;

}
public ProdutoBuilder adicionarNome(String nome){

this.nome = nome;

return this;

}

public ProdutoBuilder adicionarQuantidade(Integer quantidade){

this.quantidade = quantidade;

return this;

}


public ProdutoBuilder adicionarValor(Double valor){

this.valor = valor;

return this;

}

public ProdutoBuilder adicionarData(String data){

this.data = data;

return this;

}

public void builder(){
   ControleDeProdutoPO.escrever(ControleDeProdutoPO.inputCodigo, codigo);
        ControleDeProdutoPO.escrever(ControleDeProdutoPO.inputNome, nome);
        ControleDeProdutoPO.escrever(ControleDeProdutoPO.inputQuantidade, (quantidade != null ) ? quantidade.toString() : "");
        ControleDeProdutoPO.escrever(ControleDeProdutoPO.inputValor, (valor != null ) ? valor.toString() : "");
        ControleDeProdutoPO.escrever(ControleDeProdutoPO.inpuData, data);

        ControleDeProdutoPO.buttonSalvar.click();

}
}