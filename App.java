package GerenciamentoBiblioteca;

import java.util.Scanner;
import GerenciamentoBiblioteca.classes.Biblioteca;
import GerenciamentoBiblioteca.classes.Utils;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        Utils util = new Utils();

        while (true) {
            util.menu();

            System.out.print("Escolha uma opção: ");
            int escolha = input.nextInt();
            input.nextLine();

            switch (escolha) {
                case 1:

                    System.out.println("\n========= CADASTRAR LIVRO =========\n");
                    System.out.print("Titulo do livro: ");
                    String titulo = input.nextLine();

                    System.out.print("Autor do livro: ");
                    String autor = input.nextLine();

                    System.out.print("Ano de publicação do livro: ");
                    int anopub = input.nextInt();
        

                    biblioteca.cadastrarLivro(titulo, autor, anopub);
                    
                    break;
            
                case 2:
                    System.out.println("\n========= CADASTRAR ALUNO =========\n");

                    System.out.print("Nome: ");
                    String nome = input.nextLine();

                    System.out.print("Idade: ");
                    int idade = input.nextInt();
                    input.nextLine();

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
                    System.out.print("Escolha um livro pelo codigo: ");
                    int codigoLivro = input.nextInt();
                    System.out.println("========== ALUNOS ==========");
                    System.out.println("Qual aluno vai pegar emprestado?");
                    biblioteca.listarAlunos();
                    System.out.print("Escolha pelo codigo: ");
                    int codigoAluno = input.nextInt();
                    biblioteca.realizarEmprestimo(codigoLivro, codigoAluno);
                    break;

                case 7:
                    System.out.println("\nQual livro deseja devolver?\n");
                    biblioteca.listarEmprestimos();
                    System.out.print("Digite o codigo do emprestimo: ");
                    int codigo = input.nextInt();
                    biblioteca.realizarDevolucao(codigo);
                    break;

                case 8:
                    System.out.println("========== LIVROS EMPRESTADOS ==========");
                    biblioteca.listarEmprestimos();
                    break;
                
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
