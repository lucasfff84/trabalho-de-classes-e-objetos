public class ProjetoLivraria {
    public static void main(String[] args) {
        
        Livro livro1 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", 59.90, 10);
        Livro livro2 = new Livro("1984", "George Orwell", 39.90, 5);

        
        livro1.setTitulo("O Senhor dos Anéis: A Sociedade do Anel");
        livro1.setPreco(69.90);
        livro2.setQuantidadeEstoque(8);

        
        System.out.println("Livro 1:");
        System.out.println("Título: " + livro1.getTitulo());
        System.out.println("Autor: " + livro1.getAutor());
        System.out.println("Preço: R$" + livro1.getPreco());
        System.out.println("Quantidade em estoque: " + livro1.getQuantidadeEstoque());

        System.out.println("\nLivro 2:");
        System.out.println("Título: " + livro2.getTitulo());
        System.out.println("Autor: " + livro2.getAutor());
        System.out.println("Preço: R$" + livro2.getPreco());
        System.out.println("Quantidade em estoque: " + livro2.getQuantidadeEstoque());

        
        livro1.vender(3); 
        livro2.atualizarPreco(45.00); 

        
        System.out.println("\nApós operações:");
        System.out.println("Livro 1 - Estoque após venda: " + livro1.getQuantidadeEstoque());
        System.out.println("Livro 2 - Novo preço: R$" + livro2.getPreco());
    }
}


class Livro {
    private String titulo;
    private String autor;
    private double preco;
    private int quantidadeEstoque;

    
    public Livro(String titulo, String autor, double preco, int quantidadeEstoque) {
        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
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

    
    public void vender(int quantidade) {
        if (quantidade <= quantidadeEstoque) {
            quantidadeEstoque -= quantidade;
            System.out.println("Venda de " + quantidade + " unidade(s) de " + titulo + " realizada com sucesso!");
        } else {
            System.out.println("Estoque insuficiente para " + titulo + "!");
        }
    }

    public void atualizarPreco(double novoPreco) {
        this.preco = novoPreco;
        System.out.println("Preço de " + titulo + " atualizado para R$" + novoPreco);
    }
}