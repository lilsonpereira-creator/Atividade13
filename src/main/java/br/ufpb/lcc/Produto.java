package br.ufpb.lcc;
import java.util.Objects;
public class Produto {
    private String codigo;
    private String nome;
    private String categoria;
    private double preco;
    private int quantidade;

    public Produto() {
        this("", "", "", 0.0, 0);
    }

    public Produto(String codigo, String nome, String categoria, double preco, int quantidade) {
        this.codigo = codigo;
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Produto other = (Produto) obj;
        return Objects.equals(codigo, other.codigo);
    }

    @Override
    public String toString() {
        return String.format("Código: %s | Produto: %s (%s) | Preço: R$ %.2f | Estoque: %d un.",
                this.codigo, this.nome, this.categoria, this.preco, this.quantidade);
    }
}
