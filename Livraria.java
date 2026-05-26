

import java.util.ArrayList;

public class Livraria {

    private ArrayList<Livro> livros;
    private ArrayList<Cliente> clientes;

    public Livraria() {
        livros = new ArrayList<>();
        clientes = new ArrayList<>();
    }

    // ==========================
    // LIVROS
    // ==========================

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void listarLivros() {

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }

        for (Livro livro : livros) {
            System.out.println("------------------");
            System.out.println(livro.exibirInfo());
        }
    }

    public Livro buscarLivro(int id) {

        for (Livro livro : livros) {
            if (livro.getId() == id) {
                return livro;
            }
        }

        return null;
    }

    public void removerLivro(int id) {

        Livro livro = buscarLivro(id);

        if (livro != null) {
            livros.remove(livro);
            System.out.println("Livro removido com sucesso.");
        } else {
            System.out.println("Livro não encontrado.");
        }
    }

    public void editarLivro(int id, String titulo, String autor, double preco, int estoque) {

        Livro livro = buscarLivro(id);

        if (livro != null) {
            livro.setTitulo(titulo);
            livro.setAutor(autor);
            livro.setPreco(preco);
            livro.setQuantidadeEstoque(estoque);

            System.out.println("Livro atualizado com sucesso.");
        } else {
            System.out.println("Livro não encontrado.");
        }
    }

    // ==========================
    // CLIENTES
    // ==========================

    public void adicionarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public void listarClientes() {

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        for (Cliente cliente : clientes) {
            System.out.println("------------------");
            System.out.println(cliente.exibirInfo());
        }
    }
}