import org.junit.jupiter.api.Test;

import atividade_hibernate.domain.Produto;

public class ProdutoTest {

    @Test
	public void cadastrar() {
		Produto produto = new Produto();
		produto.setNome("Produto Teste");
		produto.setPreco(100.0);
		//produtoDAO.cadastrar(produto);
	}

}
