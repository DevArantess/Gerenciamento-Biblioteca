package GerenciamentoBiblioteca;

import java.util.ArrayList;
import java.util.Scanner;

import GerenciamentoBiblioteca.classes.Aluno;
import GerenciamentoBiblioteca.classes.Biblioteca;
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
            
            switch (escolha) {
                case 1:

                    System.out.println("\n========= CADASTRAR LIVRO =========\n");
                    System.out.print("Codigo do livro: ");
                    int codigo = input.nextInt();
                    input.nextLine();

                    System.out.print("Titulo do livro: ");
                    String titulo = input.nextLine();

                    System.out.print("Autor do livro: ");
                    String autor = input.nextLine();

                    System.out.print("Ano de publicação do livro: ");
                    int anopub = input.nextInt();

                    System.out.print("Disponibilidade: [true] - Disponivel | [false] - Indisponivel: ");
                    Boolean disponibilidade = input.nextBoolean();
        

                    Livro livro = new Livro(codigo, titulo, autor, anopub, disponibilidade);
                    biblioteca.cadastrarLivro(livro);

                    break;
            
                case 2:
                    System.out.println("\n========= CADASTRAR ALUNO =========\n");

                    System.out.print("Codigo: ");
                    codigo = input.nextInt();
                    input.nextLine();

                    System.out.print("Nome: ");
                    String nome = input.nextLine();

                    System.out.print("Idade: ");
                    int idade = input.nextInt();
                    input.nextLine();

                    System.out.print("Matricula: ");
                    String matricula = input.nextLine();

                    System.out.print("Curso: ");
                    String curso = input.nextLine();

                    Aluno aluno = new Aluno(codigo, nome, idade, matricula, curso);
                    biblioteca.cadastrarAluno(aluno);
                    break;

                case 3:
                    System.out.println("\n========= LIVROS ==========\n");
                    for (Livro livros : biblioteca.getLivros()) {
                        livros.exibirDados();
                    }
                    break;
                
                case 4:
                    System.out.println("\n========= ALUNOS ==========\n");
                    for (Aluno alunos : biblioteca.getAlunos()) {
                        alunos.exibirDados();
                    }
                    break;
            }
        }
        
    }
}
