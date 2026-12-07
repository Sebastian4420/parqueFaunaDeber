package modelo;

public abstract class Invertebrado extends Animal {
    private int numeroBrazos;

    public Invertebrado(int id, String nombre, int edad, double peso, int energia, String habitat, int numeroBrazos) {
        super(id, nombre, edad, peso, energia, habitat);
        setNumeroBrazos(numeroBrazos);
    }

    public int getNumeroBrazos() {
        return numeroBrazos;
    }

    public void setNumeroBrazos(int numeroBrazos) {
        if (numeroBrazos <= 0) {
            throw new IllegalArgumentException("El número de brazos debe ser positivo.");
        }
        this.numeroBrazos = numeroBrazos;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("   Número de brazos: " + numeroBrazos);
    }
}