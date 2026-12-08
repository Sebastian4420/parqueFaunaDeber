package modelo;

import contratos.Nadador;
import contratos.Buceador;
import contratos.Caminante;

public class Foca extends Mamifero implements Nadador, Buceador, Caminante {

    public Foca(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "Corto y denso");
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (Foca) dice: Arf arf");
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

    @Override
    public void caminar() {
        if (gastarEnergia(COSTO_CAMINAR)) {
            System.out.println(getNombre() + " camina. Energía: " + getEnergia());
        }
    }

    @Override
    public Foca copia() {
        Foca c = new Foca(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTipoPelaje(getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
