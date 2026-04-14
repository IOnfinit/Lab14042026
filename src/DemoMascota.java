public class DemoMascota {
    public static void main (String[] args) {

        Gato gato1 = new Gato("Tomas", 14, true);
        Perro perro1 = new Perro("Salchicha", "Canela", 6);

        System.out.println("Informacion del gato: ");
        gato1.mostrarInfo();
        gato1.hacerSonido();

        System.out.println("Informacion del perro: ");
        perro1.mostrarInfo();
        perro1.hacerSonido();
    }
}
