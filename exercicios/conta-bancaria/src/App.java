import java.util.Scanner;

public class App {

    private final static Scanner scanner = new Scanner(System.in);
    private static Conta conta = null;

    public static void main(String[] args) throws Exception {

        var option = -1;

        do {
            System.out.println("=== Escolha uma das opções: === ");
            System.out.println("1 - Abrir Conta");
            System.out.println("2 - Consultar Saldo");
            System.out.println("3 - Consultar Cheque Especial");
            System.out.println("4 - Depositar Dinheiro");
            System.out.println("5 - Sacar Dinheiro");
            System.out.println("6 - Pagar Boleto");
            System.out.println("7 - Verificar Uso Cheque Especial");
            System.out.println("0 - Sair: ");

            option = scanner.nextInt();

            switch (option) {
                case 1 -> abrirConta();
                case 2 -> getSaldo();
                case 3 -> getValorChequeEspecial();
                case 4 -> depositar();
                case 5 -> sacar();
                case 6 -> pagarBoleto();
                case 7 -> verificarUsoCheque();
                case 0 -> System.exit(0);
                default -> System.out.println("Opção inválida!");
            }
        } while (true);
    }

    public static void abrirConta() {
        System.out.println("Insira o valor inicial para abrir a conta: ");
        var valor = scanner.nextDouble();
        conta = new Conta(valor);
    }

    public static void getSaldo() {
        if (verificarConta()) {
            System.out.println("Saldo da Conta: " + conta.getSaldo());
        } else {
            System.out.println("Nenhuma conta aberta!");
        }

    }

    public static void getValorChequeEspecial() {
        if (verificarConta()) {
            System.out.println("Saldo da Cheque Especial: " + conta.getValorChequeEspecial());
        } else {
            System.out.println("Nenhuma conta aberta!");
        }

    }

    public static void depositar() {
        if (verificarConta()) {
            System.out.println("Insira o valor para depósito:");
            var valor = scanner.nextDouble();
            conta.depositar(valor);
        } else {
            System.out.println("Nenhuma conta aberta!");
        }

    }

    public static void sacar() {
        if (verificarConta()) {
            System.out.println("Insira o valor para saque:");
            var valor = scanner.nextDouble();
            conta.sacar(valor);
        } else {
            System.out.println("Nenhuma conta aberta!");
        }
    }

    public static void pagarBoleto() {
        if (verificarConta()) {
            System.out.println("Insira o valor do boleto:");
            var valor = scanner.nextDouble();
            conta.pagarBoleto(valor);
        } else {
            System.out.println("Nenhuma conta aberta!");
        }
    }

    public static void verificarUsoCheque() {
        if (verificarConta()) {
            if (conta.getUseChequeEspecial()) {
                System.out.println("Você está usando o limite do cheque especial");
            } else {
                System.out.println("Você não está usando o limite do cheque especial");
            }
        } else {
            System.out.println("Nenhuma conta aberta!");
        }

    }

    private static boolean verificarConta() {
        return conta != null;
    }
}