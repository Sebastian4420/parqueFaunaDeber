package modelo;

import contratos.Nadador;
import contratos.Caminante;
import contratos.Corredor;

public class Perro extends Mamifero implements Nadador, Caminante, Corredor {

    public Perro(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "Corto");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Perro) dice: Guau guau");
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
    public void correr() {
        if (gastarEnergia(COSTO_CORRER)) {
            System.out.println(getNombre() + " corre. Energía: " + getEnergia());
        }
    }


    @Override
    public Perro copia() {
        Perro c = new Perro(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTipoPelaje(getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
