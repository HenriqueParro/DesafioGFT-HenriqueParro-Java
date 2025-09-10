package exercicio2;

public class ContaBancaria {

    private double saldo;

    // Construtor com saldo inicial
    public ContaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public double getSaldo() {
        return saldo;
    }

    public void exibirSaldo() {
        System.out.println("Saldo atual: R$ " + saldo);
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("O valor do depósito deve ser positivo. Operção não concluida.");
            return;
        }
        saldo += valor;
        System.out.println("Depósito realizado: R$ " + valor);
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("O valor do saque deve ser positivo. Operção não concluida.");
            return;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente para realizar o saque. Operção não concluida.");
            return;
        }
        saldo -= valor;
        System.out.println("Saque realizado: R$ " + valor);
    }
}
