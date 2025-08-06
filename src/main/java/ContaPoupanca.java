public class ContaPoupanca extends Conta {

    public ContaPoupanca(int numero, Cliente titular) {
        super (numero, titular);
    }

public void renderJuros(double taxa) {
        double juros = this.getSaldo() * taxa;
        this.depositar(juros);
        System.out.println("Juros de R$" + juros + " aplicados.");

}

@Override
    public void sacar(double valor) {
        if (valor > 0 && valor <= this.getSaldo()) {
            this.setSaldo(this.getSaldo() - valor);
            System.out.println("Saque de R$" + valor + " efetuado na conta poupanca");

        } else {
            System.out.println("Erro: saldo insuficiente");

        }

    }


}


