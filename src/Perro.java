class Perro extends Mascota{

    private String raza;

    public Perro (String raza, String nombre, int edad){
        super(nombre, edad);
        this.raza = raza;

    }

    @Override
    public void hacerSonido() {
        super.hacerSonido();
        System.out.println ("Guau");
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println ("La raza de su perro es: " + this.raza);
    }
}
