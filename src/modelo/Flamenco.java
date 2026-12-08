package modelo;

import contratos.Volador;
import contratos.Caminante;

public class Flamenco extends Ave implements Volador, Caminante {

    public Flamenco(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 1.5);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Flamenco) dice: Honk honk");
    }

    @Override
    public void volar() {
        if (gastarEnergia(COSTO_VOLAR)) {
            System.out.println(getNombre() + " vuela. Energía: " + getEnergia());
        }
    }

    @Override
    public void caminar() {
        if (gastarEnergia(COSTO_CAMINAR)) {
            System.out.println(getNombre() + " camina. Energía: " + getEnergia());
        }
    }

    @Override
    public Flamenco copia() {
        Flamenco c = new Flamenco(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setEnvergaduraAlas(getEnvergaduraAlas());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
