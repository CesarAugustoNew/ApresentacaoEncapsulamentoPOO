import java.util.Scanner;

public class MainSemCapsulamento {
    static void main() {
        Scanner sc = new Scanner(System.in);
        //Declaração de váriaveis sem encapsulamento
        //onde qualquer parte do codigo pode alterar os valores
        String nomeAluno;
        double nota1;
        double nota2;
        double media;

        //Atribuindo valores as variaveis direto no codigo, sem utilizar as convençõe de getters e setters
        System.out.print("Insira o nome do aluno: ");
        nomeAluno = sc.next();

        System.out.print("Insira a primeira nota: ");
        nota1 = sc.nextDouble();

        System.out.print("Insira a segunda nota: ");
        nota2 = sc.nextDouble();

        //calculo de media feito direto na variavel, não utilizando um metodo.
        media = (nota1 + nota2) /2;

        if(media >=7){
            System.out.printf("O aluno %s ficou com a media %.2f | Estado: Aprovado!", nomeAluno, media);
        } else if (media < 7) {
            System.out.printf("O aluno %s ficou com a media %.2f | Estado: Reprovado!", nomeAluno, media);

        }
        sc.close();

    }


}
