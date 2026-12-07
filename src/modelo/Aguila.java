package modelo;

import contratos.*;

public class Aguila extends Ave implements Volador, Caminante {

    public Aguila(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " emite un chillido agudo.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Ave";
    }

    @Override
    public Aguila copia() {
        Aguila copia = new Aguila(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }

    @Override
    public void volar() {
        if (gastarEnergia(COSTO_VOLAR)) {
            System.out.println(getNombre() + " está volando.");
        }
    }

    @Override
    public void caminar() {
        if (gastarEnergia(COSTO_CAMINAR)) {
            System.out.println(getNombre() + " está caminando.");
        }
    }
}