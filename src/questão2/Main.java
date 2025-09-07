package questão2;

public class Main {
    public static void main(String[] args) {
        Cliente c1 = new Cliente();
        c1.nome = "Eduardo";
        c1.email = "Eduardo@email.com";
        c1.telefone = "(91) 99999-9999";
        c1.cadastrar();
        c1.exibirInfo();
    }
}
