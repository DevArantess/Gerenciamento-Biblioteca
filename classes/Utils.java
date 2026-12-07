package GerenciamentoBiblioteca.classes;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Utils {
    private Scanner input;

    public Utils(Scanner input){
        this.input = input;
    }
    
    public void menu(){
        System.out.println("\n========== BIBLIOTECA ==========");
        System.out.println("1 - Cadastrar Livro");
        System.out.println("2 - Cadastrar Aluno");
        System.out.println("3 - Listar Livros");
        System.out.println("4 - Listar Alunos");
        System.out.println("5 - Buscar Livro");
        System.out.println("6 - Realizar Empréstimo");
        System.out.println("7 - Realizar Devolução");
        System.out.println("8 - Listar Empréstimos");
        System.out.println("9 - Listar historico de emprestimos");
        System.out.println("0 - Sair");
    }

    public int tratamentoErroInt(String print, int escolha){
        while (true) {
            try {
                System.out.print(print);
                escolha = input.nextInt();
                input.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Tipo de dado informado incorreto! informe um numero!");
                input.nextLine();
                continue;
            }
            break;
        }
        return escolha;
    }

}
