public abstract class Conta {

    // Atributos
    protected int numeroDaConta;
    protected double saldo;
    protected Cliente titular;

    // Construtor
    public Conta(int numero, Cliente titular) {
        this.numeroDaConta = numero;
        this.titular = titular;
    }

    // --- Getters e Setters ---
    public int getNumeroDaConta() {
        return numeroDaConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getTitular() {
        return titular;
    }

    // O setter do saldo é importante para que as subclasses possam alterá-lo
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }


    // --- Métodos da Classe ---
    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado com sucesso.");
        } else {
            System.out.println("Erro: O valor do depósito deve ser positivo.");
        }
    }

    public abstract void sacar(double valor);

    public void exibirDados() {
        System.out.println("--- Dados da Conta ---");
        System.out.println("Titular: " + this.titular.getNome());
        System.out.println("Numero da Conta: " + this.numeroDaConta);
        System.out.printf("Saldo atual: R$ %.2f\n", this.saldo);
    }
}