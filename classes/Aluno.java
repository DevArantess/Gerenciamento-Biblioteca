package GerenciamentoBiblioteca.classes;

public class Aluno extends Pessoa{
    private String matricula;
    private String curso;

    public Aluno(int codigo, String nome, int idade, String matricula, String curso){
        super(codigo, nome, idade);
        this.matricula = matricula;
        this.curso = curso;
    }

    public void exibirDados(){
        System.out.format("Codigo: %d \nNome: %s \nIdade: %d \nMatricula: %s \nCurso: %s \n\n",
            getCodigo(),
            getNome(),
            getIdade(),
            this.matricula,
            this.curso
        );
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    
}
