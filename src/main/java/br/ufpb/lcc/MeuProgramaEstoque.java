package br.ufpb.lcc;
import java.util.List;
import java.util.Scanner;
public class MeuProgramaEstoque {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        SistemaEstoque estoque = new EstoqueList();
        int opcao = 0;

        while (opcao != 6) {
            System.out.println("\n=== CONTROLE DE ESTOQUE ===");
            System.out.println("1 - Cadastrar Produto");
            System.out.println("2 - Buscar Produto por Código");
            System.out.println("3 - Listar Todos os Produtos");
            System.out.println("4 - Atualizar Preço e Quantidade");
            System.out.println("5 - Remover Produto");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = Integer.parseInt(leitor.nextLine());

            switch (opcao) {
                case 1:
                    System.out.print("Código do produto: ");
                    String codigo = leitor.nextLine();

                    System.out.print("Nome: ");
                    String nome = leitor.nextLine();

                    System.out.print("Categoria: ");
                    String categoria = leitor.nextLine();

                    System.out.print("Preço: ");
                    double preco = Double.parseDouble(leitor.nextLine());

                    System.out.print("Quantidade em estoque: ");
                    int quantidade = Integer.parseInt(leitor.nextLine());

                    Produto novoProduto = new Produto(codigo, nome, categoria, preco, quantidade);
                    if (estoque.cadastrarProduto(novoProduto)) {
                        System.out.println("Produto cadastrado com sucesso!");
                    } else {
                        System.out.println("Erro: Já existe um produto com este código.");
                    }
                    break;

                case 2:
                    System.out.print("Digite o código do produto: ");
                    String codigoBusca = leitor.nextLine();
                    try {
                        Produto encontrado = estoque.buscarProdutoPorCodigo(codigoBusca);
                        System.out.println(encontrado.toString());
                    } catch (ProdutoNaoEncontradoException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 3:
                    List<Produto> lista = estoque.listarTodosProdutos();
                    if (lista.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado no estoque.");
                    } else {
                        for (Produto p : lista) {
                            System.out.println(p.toString());
                        }
                    }
                    break;

                case 4:
                    System.out.print("Código do produto a atualizar: ");
                    String codigoAtualizar = leitor.nextLine();
                    System.out.print("Novo preço: ");
                    double novoPreco = Double.parseDouble(leitor.nextLine());
                    System.out.print("Nova quantidade: ");
                    int novaQuantidade = Integer.parseInt(leitor.nextLine());

                    try {
                        estoque.atualizarProduto(codigoAtualizar, novoPreco, novaQuantidade);
                        System.out.println("Produto atualizado com sucesso!");
                    } catch (ProdutoNaoEncontradoException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.print("Código do produto a remover: ");
                    String codigoRemover = leitor.nextLine();
                    try {
                        estoque.removerProduto(codigoRemover);
                        System.out.println("Produto removido com sucesso!");
                    } catch (ProdutoNaoEncontradoException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 6:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        leitor.close();
    }
}
