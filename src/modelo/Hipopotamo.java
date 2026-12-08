package modelo;

import contratos.Nadador;
import contratos.Caminante;

public class Hipopotamo extends Mamifero implements Nadador, Caminante {

    public Hipopotamo(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "Escaso");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Hipopotamo) dice: Jo jo jo");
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
    public Hipopotamo copia() {
        Hipopotamo c = new Hipopotamo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTipoPelaje(getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
