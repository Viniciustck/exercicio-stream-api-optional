package service;

import model.Produto;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CatalogoService {

    private List<Produto> produtos = new ArrayList<>();

    public void carregarProdutos() {
        produtos.add(new Produto("Notebook", 3500.0));
        produtos.add(new Produto("Mouse", 80.0));
        produtos.add(new Produto("Teclado", 150.0));
        produtos.add(new Produto("Monitor", 900.0));
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public List<Produto> filtrarMaioresQue100(List<Produto> produtos) {
        return produtos.stream()
                .filter(p -> p.getPreco() > 100)
                .toList();
    }

    public Optional<Produto> buscarProdutoPorNome(String nome) {
        return produtos.stream()
                .filter(p -> p.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }
}
