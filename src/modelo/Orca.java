package modelo;

import contratos.Nadador;
import contratos.Buceador;

public class Orca extends Mamifero implements Nadador, Buceador {

    public Orca(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "Sin pelaje");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Orca) dice: Clic clic");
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
    public Orca copia() {
        Orca c = new Orca(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTipoPelaje(getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
