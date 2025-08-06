import java.util.ArrayList;
import java.util.List;

public class Banco {
    private String nome;
    private List<Conta> contas;

    public Banco(String nome) {
        this.nome = nome;
        this.contas = new ArrayList<>();
    }
    public String getNome() {
        return this.nome;
    }
    public void abrirConta(Cliente titular, String tipoConta) {
        int novoNumeroConta = contas.size() + 1;
        Conta novaConta = null;

        if (tipoConta.equalsIgnoreCase("corrente")) {
            novaConta = new ContaCorrente(novoNumeroConta, titular);
        } else if (tipoConta.equalsIgnoreCase("poupanca")) {
            novaConta = new ContaPoupanca(novoNumeroConta, titular);
        }

        if (novaConta != null) {
            contas.add(novaConta);
            System.out.println("Conta " + tipoConta + " número " + novoNumeroConta + " aberta para " + titular.getNome());
        } else {
            System.out.println("Erro: Tipo de conta inválido.");
        }
    }

    public Conta buscarConta(int numero) {
        for (Conta conta : contas) {
            if (conta.getNumeroDaConta() == numero) {
                return conta;
            }
        }
        return null;
    }
}
