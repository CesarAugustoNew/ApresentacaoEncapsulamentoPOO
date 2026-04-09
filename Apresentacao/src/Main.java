import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        Aluno gAluno = new Aluno();

        System.out.print("Digite o nome do aluno: ");
        gAluno.setNome(read.nextLine());

        double nota1;
        while (true) {
            System.out.print("Digite a primeira nota (0 a 10): ");
            nota1 = read.nextDouble();

            if (nota1 >= 0 && nota1 <= 10) {
                gAluno.setNota1(nota1);
                break;
            } else {
                System.out.println("Valor inválido! Tente novamente.");
            }
        }

        double nota2;
        while (true) {
            System.out.print("Digite a segunda nota (0 a 10): ");
            nota2 = read.nextDouble();

            if (nota2 >= 0 && nota2 <= 10) {
                gAluno.setNota2(nota2);
                break;
            } else {
                System.out.println("Valor inválido! Tente novamente.");
            }
        }

        System.out.println("\nAluno: " + gAluno.getNome());
        System.out.println("Média: " + gAluno.getMedia());
        System.out.println("Situação: " + gAluno.getSituacao());
    }
}