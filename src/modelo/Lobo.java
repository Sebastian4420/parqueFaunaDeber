package modelo;

import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;

public class Lobo extends Mamifero implements Caminante, Corredor, Nadador {

    public Lobo(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "Denso y largo");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " Lobo dice: Auuu");
    }

    @Override
    public void caminar() {
        if (gastarEnergia(COSTO_CAMINAR)) {
            System.out.println(getNombre() + " camina. Energía: " + getEnergia());
        }
    }

    @Override
    public void correr() {
        if (gastarEnergia(COSTO_CORRER)) {
            System.out.println(getNombre() + " corre. Energía: " + getEnergia());
        }
    }

    @Override
    public void nadar() {
        if (gastarEnergia(COSTO_NADAR)) {
            System.out.println(getNombre() + " nada. Energía: " + getEnergia());
        }
    }

    @Override
    public Lobo copia() {
        Lobo c = new Lobo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTipoPelaje(getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}

