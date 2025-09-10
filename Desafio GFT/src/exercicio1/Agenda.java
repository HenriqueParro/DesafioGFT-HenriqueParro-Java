package exercicio1;


public class Agenda {

    public static void main(String[] args) {
        Contatos c1 = new Contatos("João", "1234-5678");
        Contatos c2 = new Contatos("Maria", "9876-5432");
        Contatos c3 = new Contatos("Pedro", "5555-0000");
        Contatos c4 = new Contatos("Ana", "2222-3333");
        Contatos c5 = new Contatos("Lucas", "4444-8888");

        // Exibindo contatos
        System.out.println("Lista de contatos:");
        c1.exibir();
        c2.exibir();
        c3.exibir();
        c4.exibir();
        c5.exibir();
    }
}
