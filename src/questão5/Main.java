package questão5;

public class Main {
    public static void main(String[] args) {
        Carro c1 = new Carro();
        Carro c2 = new Carro();

        c1.marca = "Toyota";
        c1.modelo = "Corolla";
        c1.ano = 2020;

        c2.marca = "Honda";
        c2.modelo = "Civic";
        c2.ano = 2018;

        c1.mostrarInfo();
        c2.mostrarInfo();

        c2.ano = 2023;

        c2.mostrarInfo();

        c1.ligar();
        c2.ligar();
    }
}