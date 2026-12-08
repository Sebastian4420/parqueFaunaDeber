package modelo;

import contratos.Volador;
import contratos.Nadador;
import contratos.Caminante;

public class Ganso extends Ave implements Volador, Nadador, Caminante {

    public Ganso(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 1.5);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Ganso) dice: Honk honk");
    }

    @Override
    public void volar() {
        if (gastarEnergia(COSTO_VOLAR)) {
            System.out.println(getNombre() + " vuela. Energía: " + getEnergia());
        }
    }

    @Override
    public void nadar() {
        if (gastarEnergia(COSTO_NADAR)) {
            System.out.println(getNombre() + " nada. Energía: " + getEnergia());
        }
    }

    @Override
    public void caminar() {
        if (gastarEnergia(COSTO_CAMINAR)) {
            System.out.println(getNombre() + " camina. Energía: " + getEnergia());
        }
    }

    @Override
    public Ganso copia() {
        Ganso c = new Ganso(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setEnvergaduraAlas(getEnvergaduraAlas());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
