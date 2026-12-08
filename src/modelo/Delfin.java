package modelo;

import contratos.Nadador;
import contratos.Buceador;

public class Delfin extends Mamifero implements Nadador, Buceador {

    public Delfin(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "Sin pelaje");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Delfin) dice: Iiik iiik");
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

    // Retorno covariante: devuelve Delfin y no Animal
    @Override
    public Delfin copia() {
        Delfin c = new Delfin(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTipoPelaje(getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
