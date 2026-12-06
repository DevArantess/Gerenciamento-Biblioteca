package GerenciamentoBiblioteca.classes;

import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Livro> livros;
    private ArrayList<Aluno> alunos;

    public Biblioteca(){
        livros = new ArrayList<Livro>();
        alunos = new ArrayList<Aluno>();
    }

    public void cadastrarLivro(Livro livro){
        livros.add(livro);
    }

    public void cadastrarAluno(Aluno aluno){
        alunos.add(aluno);
    }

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
