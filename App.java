package GerenciamentoBiblioteca;

import java.util.ArrayList;
import java.util.Scanner;

import GerenciamentoBiblioteca.classes.Aluno;
import GerenciamentoBiblioteca.classes.Biblioteca;
import GerenciamentoBiblioteca.classes.Emprestimo;
import GerenciamentoBiblioteca.classes.Livro;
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

                    // System.out.println("\n========= CADASTRAR LIVRO =========\n");
                    // System.out.print("Codigo do livro: ");
                    // int codigo = input.nextInt();
                    // input.nextLine();

                    // System.out.print("Titulo do livro: ");
                    // String titulo = input.nextLine();

                    // System.out.print("Autor do livro: ");
                    // String autor = input.nextLine();

                    // System.out.print("Ano de publicação do livro: ");
                    // int anopub = input.nextInt();

                    // System.out.print("Disponibilidade: [true] - Disponivel | [false] - Indisponivel: ");
                    // Boolean disponibilidade = input.nextBoolean();
        

                    Livro livro = new Livro(1, "Dom quixote", "Well", 1992, true);
                    Livro livro22 = new Livro(2, "Dom Casmurro", "well", 1998, true);
                    Livro livro3 = new Livro(3, "Pinoquio", "zoe", 2006, true);
                    Livro livro4 = new Livro(4, "A catinga", "Ze carlos", 2012, false);
                    biblioteca.cadastrarLivro(livro);
                    biblioteca.cadastrarLivro(livro22);
                    biblioteca.cadastrarLivro(livro3);
                    biblioteca.cadastrarLivro(livro4);
                    
                    break;
            
                case 2:
                    // System.out.println("\n========= CADASTRAR ALUNO =========\n");

                    // System.out.print("Codigo: ");
                    // codigo = input.nextInt();
                    // input.nextLine();

                    // System.out.print("Nome: ");
                    // String nome = input.nextLine();

                    // System.out.print("Idade: ");
                    // int idade = input.nextInt();
                    // input.nextLine();

                    // System.out.print("Matricula: ");
                    // String matricula = input.nextLine();

                    // System.out.print("Curso: ");
                    // String curso = input.nextLine();

                    Aluno aluno = new Aluno(1, "Binho", 20, "146a", "ADS");
                    Aluno aluno2 = new Aluno(2, "Edja", 56, "293829Q", "Enfermagem");
                    biblioteca.cadastrarAluno(aluno);
                    biblioteca.cadastrarAluno(aluno2);
                    break;

                case 3:
                    System.out.println("\n========= LIVROS ==========\n");
                    biblioteca.listarLivros();
                    break;
                
                case 4:
                    System.out.println("\n========= ALUNOS ==========\n");
                    for (Aluno alunos : biblioteca.getAlunos()) {
                        alunos.exibirDados();
                    }
                    break;
                    

                case 5:
                    System.out.println("\n========= BUSCAR LIVRO ==========\n");
                    System.out.print("Digite o titulo do livro: ");
                    String title = input.nextLine().toLowerCase();
                    ArrayList<Livro> resultado = biblioteca.buscarLivro(title);
                    if (resultado.size() > 0) {
                        for(Livro l : resultado){
                            l.exibirDados();
                        }
                    }else {
                        System.out.println("Livro não encontrado!");
                    } 
                    break;
                case 6:

                    System.out.println("Qual o livro que vai ser emprestado?");
                    System.out.println("\n========= LIVROS ==========\n");
                    ArrayList<Livro> livrosDisp = biblioteca.listarLivrosDisponiveis();
                    for (Livro l : livrosDisp) {
                        l.exibirDados();
                    }
                    System.out.print("Digite o codigo: ");
                    int codigoLivro = input.nextInt();

                    System.out.println("Qual o Aluno vai pegar emprestado?");
                    System.out.println("\n========= ALUNOS ==========\n");
                    biblioteca.listarAlunos();
                    System.out.print("Digite o codigo: ");
                    int codigoAluno = input.nextInt();

                    biblioteca.realizarEmprestimo(codigoLivro, codigoAluno);
                    break;

                case 7:
                    System.out.println("\nQual livro deseja devolver?");
                    ArrayList<Livro> livrosidisp = biblioteca.listarLivrosIdisponiveis();
                    for (Livro l : livrosidisp) {
                        l.exibirDados();
                    }
                    System.out.print("Digite o codigo: ");
                    int codigo = input.nextInt();
                    biblioteca.realizarDevolucao(codigo);
                    break;

                case 8:
                    System.out.println("========== LIVROS EMPRESTADOS ==========");
                    ArrayList<Emprestimo> livrosEmprestados = biblioteca.listarEmprestimos();
                    if (livrosEmprestados.size() > 0) {
                        for (Emprestimo emprestimo : livrosEmprestados) {
                            emprestimo.getLivro().exibirDados();
                        }   
                    }else{
                        System.out.println("Nenhum livro emprestado!");
                    }

                    break;
                
                default:
                    System.out.println("Opção invalida");
            }
            
            if (escolha == 0) {
                System.out.println("Até mais!");
                input.close();
                break;
            }
        }
        
    }
}
