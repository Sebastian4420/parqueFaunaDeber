package modelo;

import contratos.Caminante;
import contratos.Corredor;

public class Avestruz extends Ave implements Caminante, Corredor {

    public Avestruz(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 2.0);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Avestruz) dice: Bum bum");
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
    public Avestruz copia() {
        Avestruz c = new Avestruz(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setEnvergaduraAlas(getEnvergaduraAlas());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
