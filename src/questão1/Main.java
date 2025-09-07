package questão1;

public class Main {
    public static void main(String[] args) {
        Livro obj1 = new Livro();
        Livro obj2 = new Livro();

        obj1.titulo = "Harry Potter e a Pedra Filosofal";
        obj1.numeroPaginas = 304;
        obj1.anoPublicacao = 1997;
        obj1.preco = 25.90;

        obj2.titulo = "O Senhor dos Anéis - A Sociedade do Anel";
        obj2.numeroPaginas = 576;
        obj2.anoPublicacao = 1954;
        obj2.preco = 49.90;

        obj1.exibirInfo();
        obj2.exibirInfo();

        obj1.cadastrar();
        double frete1 = obj1.calcFrete("66097-055");
        System.out.printf("Frete do Livro 1: R$ %.2f\n", frete1);

    }
}
