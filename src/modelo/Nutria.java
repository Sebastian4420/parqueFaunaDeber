package modelo;

import contratos.Nadador;
import contratos.Caminante;
import contratos.Buceador;

public class Nutria extends Mamifero implements Nadador, Caminante, Buceador {

    public Nutria(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "Denso e impermeable");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Nutria) dice: Iip iip");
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
    public Nutria copia() {
        Nutria c = new Nutria(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTipoPelaje(getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
