package GerenciamentoBiblioteca;

import java.util.Scanner;
import GerenciamentoBiblioteca.classes.Biblioteca;
import GerenciamentoBiblioteca.classes.Utils;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        Utils util = new Utils(input);

        while (true) {
            util.menu();
            int escolha = 0;
            escolha = util.tratamentoErroInt("Escolha uma opção(0-9): ", escolha);

            switch (escolha) {
                case 1:

                    System.out.println("\n========= CADASTRAR LIVRO =========\n");
                    System.out.print("Titulo do livro: ");
                    String titulo = input.nextLine();

                    System.out.print("Autor do livro: ");
                    String autor = input.nextLine();

                    int anopub = 0;
                    anopub = util.tratamentoErroInt("Ano de publicação do livro: ", anopub);
        

                    biblioteca.cadastrarLivro(titulo, autor, anopub);
                    
                    break;
            
                case 2:
                    System.out.println("\n========= CADASTRAR ALUNO =========\n");

                    System.out.print("Nome: ");
                    String nome = input.nextLine();

                    int idade = 0;
                    idade = util.tratamentoErroInt("Idade: ", idade);

                    System.out.print("Matricula: ");
                    String matricula = input.nextLine();

                    System.out.print("Curso: ");
                    String curso = input.nextLine();

                    biblioteca.cadastrarAluno(nome, idade, matricula, curso);
                    break;

                case 3:
                    System.out.println("\n========= LIVROS ==========\n");
                    biblioteca.listarLivros();
                    break;
                
                case 4:
                    System.out.println("\n========= ALUNOS ==========\n");
                    biblioteca.listarAlunos();
                    break;
                    

                case 5:
                    System.out.println("\n========= BUSCAR LIVRO ==========\n");
                    System.out.print("Digite o titulo do livro: ");
                    String title = input.nextLine().toLowerCase();
                    biblioteca.buscarLivro(title);
                    
                    break;

                case 6:
                    System.out.println("\n========= LIVROS ==========\n");
                    System.out.println("Qual o livro que vai ser emprestado\n");
                    biblioteca.listarLivros();
                    int codigoLivro = 0;
                    codigoLivro = util.tratamentoErroInt("\nEscolha um Livro pelo codigo: ", codigoLivro);

                    System.out.println("========== ALUNOS ==========");
                    System.out.println("Qual aluno vai pegar emprestado?");
                    biblioteca.listarAlunos();
                    int codigoAluno = 0;
                    codigoAluno = util.tratamentoErroInt("Escolha o Aluno pelo codigo: ", codigoAluno);

                    biblioteca.realizarEmprestimo(codigoLivro, codigoAluno);
                    break;

                case 7:
                    System.out.println("\nQual livro deseja devolver?\n");
                    biblioteca.listarEmprestimos();
                    int codigo = 0;
                    codigo = util.tratamentoErroInt("Digite o codigo do emprestimo: ", codigo);
                    biblioteca.realizarDevolucao(codigo);
                    break;

                case 8:
                    System.out.println("========== LIVROS EMPRESTADOS ==========");
                    biblioteca.listarEmprestimos();
                    break;


                case 9:
                    System.out.println("========== HISTORICO LIVROS EMPRESTADOS ==========");
                    biblioteca.listarHistoricoEmprestimos();
                case 0:
                    break;
                
                default:
                    System.out.println("Opção invalida");
                    break;
            }
            
            if (escolha == 0) {
                System.out.println("Até mais!");
                input.close();
                break;
            }
        }
        
    }
}
