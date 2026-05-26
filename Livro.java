public class Livro {

    private int id;
    private String titulo;
    private String autor;
    private double preco;
    private int quantidadeEstoque;

    public Livro(int id, String titulo, String autor, double preco, int quantidadeEstoque) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public String exibirInfo() {
        return "ID: " + id +
                "\nTítulo: " + titulo +
                "\nAutor: " + autor +
                "\nPreço: R$ " + preco +
                "\nEstoque: " + quantidadeEstoque;
    }
}