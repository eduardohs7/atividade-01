package questão3;

public class Main {
    public static void main(String[] args) {
        Aluno a1 = new Aluno();
        Aluno a2 = new Aluno();

        a1.nome = "Maria";
        a1.matricula = 1001;
        a1.notaAv1 = 8.0;
        a1.notaAv2 = 7.5;

        a2.nome = "João";
        a2.matricula = 1002;
        a2.notaAv1 = 5.0;
        a2.notaAv2 = 6.0;

        a1.mostrarDados();
        a2.mostrarDados();

        a2.notaAv2 = 7.5;

        a2.mostrarDados();

        a1.verificarAprovacao();
        a2.verificarAprovacao();
    }
}