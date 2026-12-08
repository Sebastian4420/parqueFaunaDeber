package modelo;

import contratos.Caminante;
import contratos.Nadador;

public class Elefante extends Mamifero implements Caminante, Nadador {

    public Elefante(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "Escaso");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Elefante) dice: Prrrrr (trompeta)");
    }

    @Override
    public void caminar() {
        if (gastarEnergia(COSTO_CAMINAR)) {
            System.out.println(getNombre() + " camina. Energía: " + getEnergia());
        }
    }

    @Override
    public void nadar() {
        if (gastarEnergia(COSTO_NADAR)) {
            System.out.println(getNombre() + " nada. Energía: " + getEnergia());
        }
    }

    @Override
    public Elefante copia() {
        Elefante c = new Elefante(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTipoPelaje(getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
