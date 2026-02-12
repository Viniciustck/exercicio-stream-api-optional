package app;

import model.Produto;
import service.CatalogoService;

import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        CatalogoService catalogoService = new CatalogoService();

        catalogoService.carregarProdutos();

        List<Produto> produtos = catalogoService.getProdutos();

        List<Produto> produtosCaros =
                catalogoService.filtrarMaioresQue100(produtos);

        System.out.println("Produtos com preço maior que 100:");
        produtosCaros.forEach(p ->
                System.out.println(p.getNome() + " - R$ " + p.getPreco())
        );

        Optional<Produto> produtoBuscado =
                catalogoService.buscarProdutoPorNome("Mouse");

        produtoBuscado.ifPresentOrElse(
                p -> System.out.println(
                        "Produto encontrado: " + p.getNome() + " - R$ " + p.getPreco()
                ),
                () -> System.out.println("Produto não encontrado.")
        );
    }
}
