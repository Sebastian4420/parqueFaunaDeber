package modelo;

import contratos.Nadador;
import contratos.Caminante;
import contratos.Buceador;

public class Pinguino extends Ave implements Nadador, Caminante, Buceador {

    public Pinguino(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 0.7);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Pinguino) dice: Pii pii");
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
    public void bucear() {
        if (gastarEnergia(COSTO_BUCEAR)) {
            System.out.println(getNombre() + " bucea. Energía: " + getEnergia());
        }
    }

    @Override
    public Pinguino copia() {
        Pinguino c = new Pinguino(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setEnvergaduraAlas(getEnvergaduraAlas());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
