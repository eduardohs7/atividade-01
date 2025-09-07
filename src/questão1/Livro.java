package questão1;

public class Livro {
String titulo;
int numeroPaginas;
int anoPublicacao;
double preco;

void cadastrar() {
    System.out.println("Cadastrando no banco de dados...");
}

double calcFrete(String cep) {
    System.out.println("Calculando frete para o CEP " + cep);
    return cep.startsWith("66") ? 10.0 : 20.0;
}

void exibirInfo() {
    System.out.println("Título: " + titulo);
    System.out.println("Número de páginas: " + numeroPaginas);
    System.out.println("Ano de publicação: " + anoPublicacao);
    System.out.println("Preço: R$ " + preco);
    System.out.println("----------------------------");
}
}