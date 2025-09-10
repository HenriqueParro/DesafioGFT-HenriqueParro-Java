package exercicio1;

public class Contatos {

    private String nome;
    private String telefone;

    // Construtor
    public Contatos(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    // Método para exibir os dados no formato pedido
    public void exibir() {
        System.out.println("Nome: " + nome + ", Telefone: " + telefone);
    }
}
