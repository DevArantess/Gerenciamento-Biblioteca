package GerenciamentoBiblioteca.classes;

public class Livro {
    private int codigo;
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private boolean disponivel;

    public Livro(int codigo, String titulo, String autor, int anoPublicacao, boolean disponivel){
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = disponivel;
    }

    public boolean emprestar(){
        if (this.disponivel) {
            return true;
        }else{
            return false;
        }
    }

    public void devolver(){
        if (this.disponivel) {
            System.out.format("Livro %s devolvido!");
            this.disponivel = true;
        }else {
            System.out.format("Livro %s Não estava emprestado!");
        }
    }

    public void exibirDados(){
        System.out.println();
        System.out.format("Codigo: % d \nTitulo: %s \nAutor: %s \nAno de publicação: %d \nDisponivel: %b\n", this.codigo, this.titulo, this.autor, this.anoPublicacao, this.disponivel);
        System.out.println("------------------------");
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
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

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    
}
