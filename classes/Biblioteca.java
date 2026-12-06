package GerenciamentoBiblioteca.classes;

import java.time.LocalDate;
import java.util.ArrayList;

public class Biblioteca {
    // Atributos
    private ArrayList<Livro> livros;
    private ArrayList<Aluno> alunos;
    private ArrayList<Emprestimo> emprestimos;

    // Metodo construtor
    public Biblioteca(){
        livros = new ArrayList<Livro>();
        alunos = new ArrayList<Aluno>();
        emprestimos = new ArrayList<>();
    }

    // Metodos especificos
    public void cadastrarLivro(Livro livro){
        livros.add(livro);
    }


    public void cadastrarAluno(Aluno aluno){
        alunos.add(aluno);
    }


    public ArrayList<Livro> buscarLivro(String titulo){
        ArrayList<Livro> encontrado = new ArrayList<>();

        for (Livro livro : livros) {
            if (livro.getTitulo().toLowerCase().contains(titulo)) {
                encontrado.add(livro);
            }
        }
        return encontrado;
    }


    public void listarLivros(){
        for (Livro livro : livros) {
            livro.exibirDados();
        }
    }

    public ArrayList<Livro> listarLivrosDisponiveis(){
        ArrayList<Livro> dispLivros = new ArrayList<>();
        for (Livro livro : livros) {
            if (livro.isDisponivel()) {
                dispLivros.add(livro);
            }  
        }
        return dispLivros;
    }

    public void listarAlunos(){
        for (Aluno aluno : getAlunos()) {
            aluno.exibirDados();
        }
    }


    public void realizarEmprestimo(int codigoLivro, int codigoAluno){
        for (Livro livro : livros) {
            for (Aluno aluno : alunos) {
                if (livro.getCodigo() == codigoLivro && aluno.getCodigo() == codigoAluno) {
                    if (livro.isDisponivel()) {
                        livro.setDisponivel(false);
                        emprestimos.add(new Emprestimo(this.emprestimos.size(), aluno, livro));
                        System.out.println("Livro emprestado!");
                    }else{
                        System.out.println("Livro ja emprestado");
                    }
                    
                }
            }
        }
    }


    // Metodos getters e setters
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

    
}
