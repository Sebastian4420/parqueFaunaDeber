package modelo;

import contratos.Caminante;
import contratos.Trepador;

public class Mono extends Mamifero implements Caminante, Trepador {

    public Mono(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "Largo");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Mono) dice: Uh uh ah ah");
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

    // Retorno covariante: devuelve Mono y no Animal
    @Override
    public Mono copia() {
        Mono c = new Mono(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTipoPelaje(getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
