import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import model.Categoria;
import model.Produto;

public class ProdutoTest {

    @Test
    public void testGerarPrecoSugerido_comProdutosDaMesmaCategoria() throws Exception {
        Categoria cat1 = new Categoria(1, "Adubo");

        Produto produtoBase = new Produto(100, "Adubo novo", "", 100.0, 150.0, 10, cat1);

        Produto p1 = new Produto(1, "Adubo A", "", 80.0, 120.0, 5, cat1);  
        Produto p2 = new Produto(2, "Adubo B", "", 70.0, 105.0, 8, cat1);  
        Produto p3 = new Produto(3, "Adubo C", "", 90.0, 126.0, 2, cat1); 

        List<Produto> produtosMesmaCategoria = new ArrayList<>();
        produtosMesmaCategoria.add(p1);
        produtosMesmaCategoria.add(p2);
        produtosMesmaCategoria.add(p3);

        double precoSugerido = produtoBase.gerarPrecoSugerido(produtosMesmaCategoria);

        double margemMediaEsperada = (0.5 + 0.5 + 0.4) / 3;
        double precoEsperado = produtoBase.getValorCusto() * (1 + margemMediaEsperada);

        assertEquals(precoEsperado, precoSugerido, 0.0001, "Preço sugerido calculado incorretamente");
    }

    @Test
    public void ListaVazia() {
        Categoria cat = new Categoria(1, "Fertilizante");
        Produto produtoBase = new Produto(100, "Fertilizante maneiro", "", 1.0, 1.0, 1, cat);

        List<Produto> listaVazia = new ArrayList<>();

        Exception thrown = assertThrows(Exception.class, () -> {
            produtoBase.gerarPrecoSugerido(listaVazia);
        });
        assertEquals("Nenhum produto relacionado fornecido para cálculo.", thrown.getMessage());
    }

    @Test
    public void margemNegativa() {
        Categoria cat = new Categoria(1, "a");
        Produto produtoBase = new Produto(100, "a", "a", 100.0, 150.0, 10, cat);

        // Produto com margem negativa (preço menor que custo)
        Produto p1 = new Produto(1, "Prejuizo certo", "", 100.0, 50.0, 5, cat);

        List<Produto> produtos = new ArrayList<>();
        produtos.add(p1);

        Exception thrown = assertThrows(Exception.class, () -> {
            produtoBase.gerarPrecoSugerido(produtos);
        });
        assertEquals("Margem média negativa detectada: risco de prejuízo.", thrown.getMessage());
    }
}
