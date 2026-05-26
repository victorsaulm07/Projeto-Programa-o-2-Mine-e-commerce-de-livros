 import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Livraria livraria = new Livraria();

        int opcao;

        do {

            System.out.println(" MINI E-COMMERCE LIVRARIA ");
            System.out.println("1 - Adicionar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Editar livro");
            System.out.println("4 - Remover livro");
            System.out.println("5 - Adicionar cliente");
            System.out.println("6 - Listar clientes");
            System.out.println("0 - Sair");

            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Título: ");
                    String titulo = scanner.nextLine();

                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();

                    System.out.print("Preço: ");
                    double preco = scanner.nextDouble();

                    System.out.print("Quantidade em estoque: ");
                    int estoque = scanner.nextInt();

                    Livro livro = new Livro(id, titulo, autor, preco, estoque);

                    livraria.adicionarLivro(livro);

                    System.out.println("Livro cadastrado com sucesso.");

                    break;

                case 2:

                    livraria.listarLivros();

                    break;

                case 3:

                    System.out.print("Digite o ID do livro: ");
                    int idEditar = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Novo título: ");
                    String novoTitulo = scanner.nextLine();

                    System.out.print("Novo autor: ");
                    String novoAutor = scanner.nextLine();

                    System.out.print("Novo preço: ");
                    double novoPreco = scanner.nextDouble();

                    System.out.print("Novo estoque: ");
                    int novoEstoque = scanner.nextInt();

                    livraria.editarLivro(
                            idEditar,
                            novoTitulo,
                            novoAutor,
                            novoPreco,
                            novoEstoque
                    );

                    break;

                case 4:

                    System.out.print("Digite o ID do livro para remover: ");
                    int idRemover = scanner.nextInt();

                    livraria.removerLivro(idRemover);

                    break;

                case 5:

                    System.out.print("ID: ");
                    int idCliente = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("CPF: ");
                    String cpf = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    Cliente cliente = new Cliente(idCliente, nome, cpf, email);

                    livraria.adicionarCliente(cliente);

                    System.out.println("Cliente cadastrado com sucesso.");

                    break;

                case 6:

                    livraria.listarClientes();

                    break;

                case 0:

                    System.out.println("Encerrando sistema...");

                    break;

                default:

                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}

