package modelo;

import contratos.Nadador;
import contratos.Buceador;

public class Pulpo extends Invertebrado implements Nadador, Buceador {

    public Pulpo(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "Blando");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Pulpo) dice: (silencio)");
    }

    @Override
    public void nadar() {
        if (gastarEnergia(COSTO_NADAR)) {
            System.out.println(getNombre() + " nada. Energía: " + getEnergia());
        }
    }

    @Override
    public void bucear() {
        if (gastarEnergia(COSTO_BUCEAR)) {
            System.out.println(getNombre() + " bucea. Energía: " + getEnergia());
        }
    }
    @Override
    public Pulpo copia() {
        Pulpo c = new Pulpo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTipoCuerpo(getTipoCuerpo());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
