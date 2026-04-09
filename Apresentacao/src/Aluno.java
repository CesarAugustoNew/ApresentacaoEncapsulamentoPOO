public class Aluno {

    private String nome;
    private double nota1;
    private double nota2;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setNota1(double nota1) {
        if (nota1 >= 0 && nota1 <= 10) {
            this.nota1 = nota1;
        } else {
            System.out.println("Nota 1 inválida!");
        }
    }

    public void setNota2(double nota2) {
        if (nota2 >= 0 && nota2 <= 10) {
            this.nota2 = nota2;
        } else {
            System.out.println("Nota 2 inválida!");
        }
    }

    public double getMedia() {
        return (nota1 + nota2) / 2;
    }

    public String getSituacao() {
        if (getMedia() >= 6) {
            return "Aprovado";
        } else {
            return "Reprovado";
        }
    }
}