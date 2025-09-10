package exercicio2;


public class CaixaEletronico {
    public static void main(String[] args) {
        // Criando 3 contas com saldos iniciais
        ContaBancaria conta1 = new ContaBancaria(1000);
        ContaBancaria conta2 = new ContaBancaria(500);
        ContaBancaria conta3 = new ContaBancaria(0);

        System.out.println("=== Operações Conta 1 ===");
        conta1.exibirSaldo();
        conta1.depositar(200);
        conta1.sacar(300);
        conta1.exibirSaldo();

        System.out.println("\n=== Operações Conta 2 ===");
        conta2.exibirSaldo();
        conta2.sacar(100);
        conta2.depositar(700);
        conta2.exibirSaldo();

        System.out.println("\n=== Operações Conta 3 ===");
        conta3.exibirSaldo();
        conta3.depositar(1500);
        conta3.sacar(2000); // vai falhar (saldo insuficiente)
        conta3.sacar(500);
        conta3.exibirSaldo();
    }
}
