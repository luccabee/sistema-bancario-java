public class ContaCorrente extends Conta {
    private double limiteChequeEspecial = 100.0;

    public ContaCorrente(int numero, Cliente titular) {
        super(numero, titular);
    }

@Override
    public void sacar(double valor) {
if (valor > 0 && valor <= (this.getSaldo() + limiteChequeEspecial)){
        this.setSaldo(this.getSaldo() - valor);

        System.out.println("Saque de R$" + valor + "efetuado da conta corrente");
    } else {
        System.out.println("Erro : saldo e limite insuficiente ");

    }


    }

}


