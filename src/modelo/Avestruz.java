package modelo;

import contratos.*;

public class Avestruz extends Ave implements Caminante, Corredor {

    public Avestruz(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " emite un graznido grave.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Ave";
    }

    @Override
    public Avestruz copia() {
        Avestruz copia = new Avestruz(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }

    @Override
    public void caminar() {
        if (gastarEnergia(COSTO_CAMINAR)) {
            System.out.println(getNombre() + " está caminando.");
        }
    }

    @Override
    public void correr() {
        if (gastarEnergia(COSTO_CORRER)) {
            System.out.println(getNombre() + " está corriendo.");
        }
    }
}