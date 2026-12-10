package br.ufpb.lcc;
import java.util.List;
import java.util.ArrayList;
public class EstoqueList implements SistemaEstoque{
    private List<Produto> produtos;

    public EstoqueList() {
        this.produtos = new ArrayList<>();
    }

    @Override
    public boolean cadastrarProduto(Produto produto) {
        if (produto != null && !this.produtos.contains(produto)) {
            this.produtos.add(produto);
            return true;
        }
        return false;
    }

    @Override
    public Produto buscarProdutoPorCodigo(String codigo) throws ProdutoNaoEncontradoException {
        for (Produto p : this.produtos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        throw new ProdutoNaoEncontradoException("Produto com código '" + codigo + "' não foi encontrado.");
    }

    @Override
    public List<Produto> listarTodosProdutos() {
        return this.produtos;
    }

    @Override
    public void atualizarProduto(String codigo, double novoPreco, int novaQuantidade)
            throws ProdutoNaoEncontradoException {
        Produto produto = buscarProdutoPorCodigo(codigo);
        produto.setPreco(novoPreco);
        produto.setQuantidade(novaQuantidade);
    }

    @Override
    public void removerProduto(String codigo) throws ProdutoNaoEncontradoException {
        Produto produto = buscarProdutoPorCodigo(codigo);
        this.produtos.remove(produto);
    }
}
