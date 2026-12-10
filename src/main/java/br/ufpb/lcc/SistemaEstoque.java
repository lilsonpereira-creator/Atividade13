package br.ufpb.lcc;

import java.util.List;

public interface SistemaEstoque {
    public boolean cadastrarProduto(Produto produto);

    Produto buscarProdutoPorCodigo(String codigo) throws ProdutoNaoEncontradoException;

    public List<Produto> listarTodosProdutos();

    public void atualizarProduto(String codigo, double novoPreco, int novaQuantidade) throws ProdutoNaoEncontradoException;


        public void removerProduto(String codigo) throws ProdutoNaoEncontradoException;
}
