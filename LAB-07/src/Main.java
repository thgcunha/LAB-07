public class Main {
    public static void main(String[] args) {
        Carro meuCarro = new Carro("Toyota", "Corolla", 2023, 150.0, 4, "Flex");
        Moto minhaMoto = new Moto("Honda", "CB 500", 2022, 80.0, 500, "Elétrica");

        // Demonstração dos cálculos
        int diasLocacao = 5;

        System.out.println("Veículo: " + meuCarro.modelo + " | Dias: " + diasLocacao);
        System.out.println("Custo Total: R$ " + meuCarro.calcularCustoLocacao(diasLocacao));



        System.out.println("Veículo: " + minhaMoto.modelo + " | Dias: 3");
        System.out.println("Custo Total: R$ " + minhaMoto.calcularCustoLocacao(3));
    }
}
