import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double saldo = 1000;
        int opcao = 0;

        while (opcao != 4) {

            mostrarMenu();
            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    mostrarSaldo(saldo);
                    break;

                case 2:
                    saldo = depositar(scanner, saldo);
                    break;

                case 3:
                    saldo = sacar(scanner, saldo);
                    break;
            }
        }
    }

    public static void mostrarMenu() {

        System.out.println("\nEscolha uma opção:");
        System.out.println("========");
        System.out.println("1 - Ver saldo");
        System.out.println("2 - Depositar");
        System.out.println("3 - Sacar");
        System.out.println("4 - Sair");
    }

    public static double depositar(Scanner scanner, double saldo) {

        System.out.println("Digite quanto quer depositar:");
        double valor = scanner.nextDouble();

        saldo = saldo + valor;

        System.out.println("Você depositou: " + valor + " reais!");

        return saldo;
    }

    public static double sacar(Scanner scanner, double saldo) {

        System.out.println("Digite quanto quer sacar:");
        double saque = scanner.nextDouble();

        if (saque > saldo) {
            System.out.println("Saldo insuficiente!");
            return saldo;
        }

        saldo = saldo - saque;

        System.out.println("Você sacou: " + saque + " reais!");

        return saldo;
    }

    public static void mostrarSaldo(double saldo) {
        System.out.println("Seu saldo é de: " + saldo + " reais");
    }
}