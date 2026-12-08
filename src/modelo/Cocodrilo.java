package modelo;

import contratos.Nadador;
import contratos.Caminante;

public class Cocodrilo extends Reptil implements Nadador, Caminante {

    public Cocodrilo(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 30.0);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Cocodrilo) dice: Grrrr");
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
    public Cocodrilo copia() {
        Cocodrilo c = new Cocodrilo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTemperaturaCorporal(getTemperaturaCorporal());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
