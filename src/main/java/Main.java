import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Banco banco = new Banco("Banco LZ");

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- Bem-vindo ao " + banco.getNome() + " ---");
            System.out.println("1. Abrir uma nova conta");
            System.out.println("2. Acessar uma conta existente");
            System.out.println("3. Sair");
            System.out.print(">>> Escolha uma opção: ");

            try {
                int opcaoPrincipal = scanner.nextInt();
                scanner.nextLine();

                switch (opcaoPrincipal) {
                    case 1:
                        abrirNovaConta();
                        break;
                    case 2:
                        acessarContaExistente();
                        break;
                    case 3:
                        System.out.println("Obrigado por usar nossos serviços! Volte sempre.");
                        return;
                    default:
                        System.out.println("Opção inválida, tente novamente!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Por favor, digite apenas números para as opções.");
                scanner.nextLine();
            }
        }
    }

    public static void abrirNovaConta() {
        System.out.println("\n--- Abertura de Conta ---");
        System.out.print("Digite o nome do titular: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o CPF do titular: ");
        String cpf = scanner.nextLine();

        System.out.print("Qual tipo de conta deseja abrir? (corrente/poupanca): ");
        String tipoConta = scanner.nextLine();

        Cliente novoCliente = new Cliente(nome, cpf);
        banco.abrirConta(novoCliente, tipoConta);
    }

    public static void acessarContaExistente() {
        System.out.println("\n--- Acesso à Conta ---");
        System.out.print("Digite o número da conta: ");

        try {
            int numeroConta = scanner.nextInt();
            scanner.nextLine();

            Conta conta = banco.buscarConta(numeroConta);

            if (conta != null) {
                menuDaConta(conta);
            } else {
                System.out.println("Erro: Conta não encontrada.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Erro: Por favor, digite um número de conta válido.");
            scanner.nextLine();
        }
    }

    public static void menuDaConta(Conta conta) {
        while (true) {
            System.out.println("\n--- Conta " + conta.getNumeroDaConta() + " | Titular: " + conta.getTitular().getNome() + " ---");
            conta.exibirDados();
            System.out.println("\nO que deseja fazer?");
            System.out.println("1. Depositar");
            System.out.println("2. Sacar");

            if (conta instanceof ContaPoupanca) {
                System.out.println("3. Ver rendimento da poupança");
            }
            System.out.println("0. Voltar ao menu principal");
            System.out.print(">>> Escolha uma opção: ");

            try {
                int opcaoConta = scanner.nextInt();
                scanner.nextLine();

                if (opcaoConta == 0) {
                    break;
                }

                switch (opcaoConta) {
                    case 1:
                        System.out.print("Digite o valor para depósito: ");
                        double valorDeposito = scanner.nextDouble();
                        conta.depositar(valorDeposito);
                        break;
                    case 2:
                        System.out.print("Digite o valor para saque: ");
                        double valorSaque = scanner.nextDouble();
                        conta.sacar(valorSaque);
                        break;
                    case 3:
                        if (conta instanceof ContaPoupanca) {
                            ((ContaPoupanca) conta).renderJuros(0.005);
                        } else {
                            System.out.println("Opção inválida.");
                        }
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada inválida.");
                scanner.nextLine();
            }
        }
    }
}