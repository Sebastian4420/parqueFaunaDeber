package modelo;

import contratos.Caminante;
import contratos.Trepador;

public class Koala extends Mamifero implements Caminante, Trepador {

    public Koala(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "Denso y suave");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Koala) dice: Brrr (gruñido)");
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
    public Koala copia() {
        Koala c = new Koala(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTipoPelaje(getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
