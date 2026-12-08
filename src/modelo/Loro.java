package modelo;

import contratos.Volador;
import contratos.Caminante;
import contratos.Trepador;

public class Loro extends Ave implements Volador, Caminante, Trepador {

    public Loro(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 0.5);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Loro) dice: Hola hola");
    }

    @Override
    public void volar() {
        if (gastarEnergia(COSTO_VOLAR)) {
            System.out.println(getNombre() + " vuela. Energía: " + getEnergia());
        }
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

    // Retorno covariante: devuelve Loro y no Animal
    @Override
    public Loro copia() {
        Loro c = new Loro(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setEnvergaduraAlas(getEnvergaduraAlas());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}

