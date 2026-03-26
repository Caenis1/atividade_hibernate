import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.hibernate.mapping.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import atividade_hibernate.dao.IProdutoDAO;
import atividade_hibernate.dao.ProdutoDAO;
import atividade_hibernate.domain.Produto;

/**
 * @author rodrigo.pires
 *
 */
public class ProdutoDAOTest {
	
	IProdutoDAO produtoDAO;
	
	public ProdutoDAOTest() {
		produtoDAO = new ProdutoDAO();
	}
	
	@AfterEach
	public void end() {
		java.util.List<Produto> list = produtoDAO.buscarTodos();
		list.forEach(prod -> produtoDAO.excluir(prod));
	}

	@Test
	public void cadastrar() {
		Produto produto = criarProduto();
		assertNotNull(produto);
		
		Produto produtoDB = produtoDAO.buscarPorID(produto.getId());
		assertNotNull(produtoDB);
		assertEquals(produto.getId(), produtoDB.getId());
		assertEquals(produto.getNome(), produtoDB.getNome());
		
//		produtoDAO.excluir(produto);
//		Produto produtoDBEx = produtoDAO.buscarPorID(produto.getId());
//		assertNull(produtoDBEx);
	}

	@Test
	public void alterar() {
		Produto produto = criarProduto();
		assertNotNull(produto);
		
		Produto produtoDB = produtoDAO.buscarPorID(produto.getId());
		assertNotNull(produtoDB);
		assertEquals(produto.getId(), produtoDB.getId());
		assertEquals(produto.getNome(), produtoDB.getNome());
		
		produtoDB.setNome("Faca");
		Produto produtoUp = produtoDAO.alterar(produtoDB);
		assertEquals("Faca", produtoUp.getNome());
		
//		produtoDAO.excluir(produto);
//		Produto produtoDBEx = produtoDAO.buscarPorID(produto.getId());
//		assertNull(produtoDBEx);
		
	}
	
	private Produto criarProduto() {
		Produto produto = new Produto();
		produto.setNome("Produto Teste");
		produto.setPreco(100.0);
		produto = produtoDAO.cadastrar(produto);
		return produto;
	}

}