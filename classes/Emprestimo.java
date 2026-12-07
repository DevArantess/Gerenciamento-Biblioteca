package GerenciamentoBiblioteca.classes;
import java.time.LocalDate;
public class Emprestimo {
    private int codigo;
    private Aluno aluno;
    private Livro livro;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucao;

    public Emprestimo(int codigo, Aluno aluno, Livro livro){
        this.codigo = codigo;
        this.aluno = aluno;
        this.livro = livro;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucaoPrevista = dataEmprestimo.plusMonths(1);
    }

    public void finalizar(){
        this.dataDevolucao = LocalDate.now();
    }

    public void exibirDados(){
        System.out.println("Codigo do emprestimo: " + this.codigo);
        System.out.format("Codigo livro: %d \nTitulo: %s \nAutor: %s \nAluno locador: %s \nMatricula: %s \nData de emprestimo: %s \nData de devolução prevista: %s\n\n", 
            livro.getCodigo(), 
            livro.getTitulo(), 
            livro.getAutor(), 
            aluno.getNome(), 
            aluno.getMatricula(),
            this.dataEmprestimo,
            this.dataDevolucaoPrevista
        );
    }
    public void exibirDadosPosDevolucao(){
        System.out.println("Codigo do emprestimo: " + this.codigo);
        System.out.format("Codigo livro: %d \nTitulo: %s \nAutor: %s \nAluno locador: %s \nMatricula: %s \nData de emprestimo: %s \nData de devolução %s\n", 
            livro.getCodigo(), 
            livro.getTitulo(), 
            livro.getAutor(), 
            aluno.getNome(), 
            aluno.getMatricula(),
            this.dataEmprestimo,
            this.dataDevolucao
        );
    }



    // Getters e setters
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(LocalDate dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    public LocalDate getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }

    public void setDataDevolucaoPrevista(LocalDate dataDevolucaoPrevista) {
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

}    