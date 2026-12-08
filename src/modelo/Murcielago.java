package modelo;

import contratos.Volador;
import contratos.Trepador;

public class Murcielago extends Mamifero implements Volador, Trepador {

    public Murcielago(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "Suave y corto");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Murcielago) dice: Chirrido agudo");
    }

    @Override
    public void volar() {
        if (gastarEnergia(COSTO_VOLAR)) {
            System.out.println(getNombre() + " vuela. Energía: " + getEnergia());
        }
    }

    @Override
    public void trepar() {
        if (gastarEnergia(COSTO_TREPAR)) {
            System.out.println(getNombre() + " trepa. Energía: " + getEnergia());
        }
    }

    @Override
    public Murcielago copia() {
        Murcielago c = new Murcielago(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTipoPelaje(getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
