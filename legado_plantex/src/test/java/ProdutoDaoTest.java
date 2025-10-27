import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.sql.SQLException;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import dao.ProdutoDao;
import model.Categoria;
import model.Produto;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class ProdutoDaoTest {

    private ProdutoDao produtoDao;

    @BeforeAll
    public void setup() {
        produtoDao = new ProdutoDao();
    }

    @Test
    public void testInserirListarAlterarExcluir() throws SQLException {
        // Create and insert a Categoria for testing (assuming Categoria with id 1 exists)
        Categoria categoria = new Categoria();
        categoria.setId(1); // Adjust based on your test DB

        // Create Produto
        Produto produto = new Produto();
        produto.setNome("Produto Teste");
        produto.setDescricao("abc");
        produto.setValorCusto(10.0);
        produto.setPreco(15.0);
        produto.setEstoque(100);
        produto.setCategoria(categoria);

        // Insert
        produtoDao.inserir(produto);

        // List products by name (partial)
        List<Produto> produtos = produtoDao.listar("Produto Teste");
        assertFalse(produtos.isEmpty(), "Nenhum produto encontrado, tem erro ai!");

        Produto produtoDB = produtos.get(0);
        assertEquals("Produto Teste", produtoDB.getNome());
        assertEquals("abc", produtoDB.getDescricao());
        assertEquals(10.0, produtoDB.getValorCusto());
        assertEquals(15.0, produtoDB.getPreco());
        assertEquals(100, produtoDB.getEstoque());
        assertEquals(1, produtoDB.getCategoria().getId());

        // Alterar produto
        produtoDB.setNome("Produto Teste Alterado");
        produtoDB.setDescricao("abc alterada");
        produtoDB.setValorCusto(20.0);
        produtoDB.setPreco(25.0);
        produtoDB.setEstoque(200);
        produtoDao.alterar(produtoDB);

        // List one by id
        Produto produtoAlterado = produtoDao.listarUm(produtoDB.getId());
        assertNotNull(produtoAlterado);
        assertEquals("Produto Teste Alterado", produtoAlterado.getNome());
        assertEquals("abc alterada", produtoAlterado.getDescricao());
        assertEquals(20.0, produtoAlterado.getValorCusto());
        assertEquals(25.0, produtoAlterado.getPreco());
        assertEquals(200, produtoAlterado.getEstoque());

        // Excluir produto
        produtoDao.excluir(produtoAlterado.getId());

        // Verify deletion
        Produto produtoExcluido = produtoDao.listarUm(produtoAlterado.getId());
        assertNull(produtoExcluido, "Produto não foi excluído");
    }
}
