package modelo;

import contratos.Caminante;
import contratos.Trepador;

public class Lagarto extends Reptil implements Caminante, Trepador {

    public Lagarto(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 28.0);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Lagarto) dice: Sss sss");
    }

    @Override
    public void caminar() {
        if (gastarEnergia(COSTO_CAMINAR)) {
            System.out.println(getNombre() + " camina. Energía: " + getEnergia());
        }
    }

    @Override
    public void trepar() {
        if (gastarEnergia(COSTO_TREPAR)) {
            System.out.println(getNombre() + " trepa. Energía: " + getEnergia());
        }
    }

    @Override
    public Lagarto copia() {
        Lagarto c = new Lagarto(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTemperaturaCorporal(getTemperaturaCorporal());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
