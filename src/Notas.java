import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {
        Scanner nota1 = new Scanner(System.in);
        Scanner nota2 = new Scanner(System.in);
        Scanner nota3 = new Scanner(System.in);
        Scanner nota4 = new Scanner(System.in);

        System.out.println("Digite a nota 1: ");
        double numero1 = nota1.nextDouble();
        System.out.println("Digite a nota 1: ");
        double numero2 = nota2.nextDouble();
        System.out.println("Digite a nota 1: ");
        double numero3 = nota3.nextDouble();
        System.out.println("Digite a nota 1: ");
        double numero4 = nota4.nextDouble();


        System.out.println("Primeira nota: " + numero1);
        System.out.println("Primeira nota: " + numero2);
        System.out.println("Primeira nota: " + numero3);
        System.out.println("Primeira nota: " + numero4);

        double media = (numero1 + numero2 + numero3 + numero4) / 4;
        System.out.println("A média das notas é: " + media);

        if(media >= 7) {
            System.out.println("Aluno Aprovado");
        }else if(media >= 5) {
            System.out.println("Aluno em Recuperação");
        }else
            System.out.println("Aluno Reprovado");
    }
}