package modelo;

import contratos.Nadador;
import contratos.Buceador;

public class Tiburon extends Pez implements Nadador, Buceador {

    public Tiburon(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "Salada");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Tiburon) dice: (silencio)");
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
    public Tiburon copia() {
        Tiburon c = new Tiburon(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTipoAgua(getTipoAgua());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
