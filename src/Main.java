public class Main {
    public static void main(String[] args) {

        Vehiculo auto = new Auto("Toyota", "Corolla", 20000, 4);
        Vehiculo moto = new Moto("Yamaha", "R15", 5000, 150);

        System.out.println("Costo del auto: $" + auto.calcularCosto());
        System.out.println("Costo de la moto: $" + moto.calcularCosto());
    }
}