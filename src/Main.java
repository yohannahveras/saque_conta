import entities.Conta;
import exceptions.RegraNegocio;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite os dados da conta:");
        System.out.print("Número: ");
        int numero = sc.nextInt();
        System.out.print("Titular: ");
        String titular = sc.nextLine();
        sc.nextLine();
        System.out.print("Saldo inicial: ");
        double saldo = sc.nextDouble();
        System.out.print("Limite de saque: ");
        double limiteSaque = sc.nextDouble();

        Conta conta = new Conta(numero, titular, saldo, limiteSaque);

        System.out.println();
        System.out.print("Digite a quantia para saque: ");
        double quantia = sc.nextDouble();

        try {
            conta.saque(quantia);
            System.out.printf("Novo saldo: %.2f", conta.getSaldo());
        }
        catch (RegraNegocio r){
            System.out.println(r.getMessage());
        }

        sc.close();
    }
}