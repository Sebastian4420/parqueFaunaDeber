package modelo;

import contratos.Caminante;
import contratos.Trepador;
import contratos.Corredor;
import contratos.Nadador;

public class Jaguar extends Mamifero implements Caminante, Trepador, Corredor, Nadador {

    public Jaguar(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "Corto con manchas");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Jaguar) dice: Roaar");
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
    public Jaguar copia() {
        Jaguar c = new Jaguar(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTipoPelaje(getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
