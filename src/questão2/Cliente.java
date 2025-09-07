package questão2;

public class Cliente {
    String nome;
    String email;
    String telefone;

    void cadastrar() {
        System.out.println("Cadastrando cliente: " + nome);
    }

    void exibirInfo() {
        System.out.println("Nome: " + nome);
        System.out.println("Email: " + email);
        System.out.println("Telefone: " + telefone);
        System.out.println("----------------------------");
    }
}