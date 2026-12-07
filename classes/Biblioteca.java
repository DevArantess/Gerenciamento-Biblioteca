package GerenciamentoBiblioteca.classes;

import java.util.ArrayList;

public class Biblioteca {
    // Atributos
    private ArrayList<Livro> livros;
    private ArrayList<Aluno> alunos;
    private ArrayList<Emprestimo> emprestimos;
    private ArrayList<Emprestimo> historicoEmprestimos;
    private int proximoCodigoLivro = 1;
    private int proximoCodigoAluno = 1;
    private int proximoCodigoEmprestimo = 1;    

    // Metodo construtor
    public Biblioteca(){
        livros = new ArrayList<Livro>();
        alunos = new ArrayList<Aluno>();
        historicoEmprestimos = new ArrayList<Emprestimo>();
        emprestimos = new ArrayList<>();
    }


    // Metodos especificos
    public int gerarCodigoLivro(){
        return proximoCodigoLivro++;
    }
    
    public int gerarCodigoAluno(){
        return proximoCodigoAluno++;
    }

    public int gerarCodigoEmprestimo(){
        return proximoCodigoEmprestimo++;
    }

    public void cadastrarLivro(String titulo, String autor, int anoPublicacao){
        Livro livro = new Livro(gerarCodigoLivro(), titulo, autor, anoPublicacao);
        livros.add(livro);
    }

    public void cadastrarAluno(String nome, int idade, String matricula, String curso){
        Aluno aluno = new Aluno(gerarCodigoAluno(), nome, idade, matricula, curso);
        alunos.add(aluno);
    }

    public void buscarLivro(String titulo){
        if (livros.size() > 0) {
            for (Livro livro : livros) {
                if (livro.getTitulo().toLowerCase().contains(titulo)) {
                    livro.exibirDados();
                }
            }
        }else {
            System.out.println("Livro não encontrado!");
        }
    }

    public void listarLivros(){
        if (livros.size() > 0){
            for (Livro livro : livros) {
                livro.exibirDados();
            }
        }else{
            System.out.println("Nenhum livro cadastrado!");
        }
    }

    public void listarAlunos(){
        if (alunos.size()> 0) {
            for (Aluno aluno : getAlunos()) {
                aluno.exibirDados();
            } 
        }else{
            System.out.println("Nenhum aluno cadastrado!");
        }
    }

    public void listarEmprestimos(){
        if (emprestimos.size() > 0){
            for (Emprestimo emprestimo : emprestimos) {
                emprestimo.exibirDados();
            }
        }else{
            System.out.println("Nenhum livro emprestado!");
        }
    }

    public void listarHistoricoEmprestimos(){
        if (historicoEmprestimos.size() > 0) {
            for (Emprestimo emprestimo : historicoEmprestimos) {
                emprestimo.exibirDadosPosDevolucao();
            }
        }
    }

    public Livro buscarLivroPorCodigo(int codigo){
        for (Livro livro : livros) {
            if (livro.getCodigo() == codigo) {
                return livro;
            }
        }
        return null;
    }

    public Aluno buscarAlunoPorCodigo(int codigo){
        for (Aluno aluno : alunos) {
            if (aluno.getCodigo() == codigo) {
                return aluno;
            }
        }
        return null;
    }

    public Emprestimo buscarEmprestimoPorCodigo(int codigo){
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getCodigo() == codigo) {
                return emprestimo;
            }
        }
        return null;
    }

    public void realizarEmprestimo(int codigoLivro, int codigoAluno){
        Livro livro = buscarLivroPorCodigo(codigoLivro);
        Aluno aluno = buscarAlunoPorCodigo(codigoAluno);

        if (livro == null || aluno == null) {
            System.out.println("Livro ou aluno não encontrado!");
            return;
        }

        if (!livro.isDisponivel()) {
            System.out.println("Livro indisponivel");
            return;
        }

        livro.emprestar();
        Emprestimo emprestimo = new Emprestimo(gerarCodigoEmprestimo(), aluno, livro);
        emprestimos.add(emprestimo);
        System.out.println("Livro emprestado com sucesso!");
    }

    public void realizarDevolucao(int codigoEmprestimo){
        Emprestimo emprestimo = buscarEmprestimoPorCodigo(codigoEmprestimo);

        if (emprestimo == null) {
            System.out.println("Emprestimo não encontrado!");
            return;
        }

        emprestimo.getLivro().devolver();
        emprestimo.finalizar();

        emprestimos.remove(emprestimo);
        historicoEmprestimos.add(emprestimo);
        
    }



    //Metodos getters e setters
    public ArrayList<Livro> getLivros() {
        return livros;
    }


    public void setLivros(ArrayList<Livro> livros) {
        this.livros = livros;
    }


    public ArrayList<Aluno> getAlunos() {
        return alunos;
    }


    public void setAlunos(ArrayList<Aluno> alunos) {
        this.alunos = alunos;
    }


    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }


    public void setEmprestimos(ArrayList<Emprestimo> emprestimos) {
        this.emprestimos = emprestimos;
    }


    public ArrayList<Emprestimo> getHistoricoEmprestimos() {
        return historicoEmprestimos;
    }


    public void setHistoricoEmprestimos(ArrayList<Emprestimo> historicoEmprestimos) {
        this.historicoEmprestimos = historicoEmprestimos;
    }    
    
}
