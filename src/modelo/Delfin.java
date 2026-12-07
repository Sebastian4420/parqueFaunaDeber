package modelo;

import contratos.*;

public class Delfin extends Mamifero implements Nadador, Buceador {

    public Delfin(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " emite chasquidos y silbidos.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }

    @Override
    public Delfin copia() {
        Delfin copia = new Delfin(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }

    @Override
    public void nadar() {
        if (gastarEnergia(COSTO_NADAR)) {
            System.out.println(getNombre() + " está nadando.");
        }
    }

    @Override
    public void bucear() {
        if (gastarEnergia(COSTO_BUCEAR)) {
            System.out.println(getNombre() + " está buceando.");
        }
    }
}