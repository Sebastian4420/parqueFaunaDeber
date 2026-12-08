package modelo;

import contratos.Caminante;
import contratos.Corredor;

public class Guepardo extends Mamifero implements Caminante, Corredor {

    public Guepardo(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "Corto con manchas");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Guepardo) dice: Miau fuerte");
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
    public Guepardo copia() {
        Guepardo c = new Guepardo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTipoPelaje(getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
