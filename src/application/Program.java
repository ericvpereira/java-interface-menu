package application;

import model.entities.*;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Operacao operacao = null;

        System.out.println("Escolha a operação:");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        System.out.print("Opção: ");
        int opcao = sc.nextInt();

        System.out.print("Digite o primeiro número: ");
        double a = sc.nextDouble();

        System.out.print("Digite o segundo número: ");
        double b = sc.nextDouble();

        switch (opcao) {
            case 1 -> operacao = new Soma();
            case 2 -> operacao = new Subtracao();
            case 3 -> operacao = new Multiplicacao();
            case 4 -> operacao = new Divisao();
            default -> {
                System.out.println("Opção inválida");
                sc.close();
                return;
            }
        }

        double resultado = operacao.executar(a, b);
        System.out.println("Resultado: " + resultado);

        sc.close();
    }

}
