package modelo;

import contratos.*;

public class Cocodrilo extends Reptil implements Nadador, Caminante, Buceador {

    public Cocodrilo(int id, String nombre, int edad, double peso, int energia, String habitat, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, temperaturaCorporal);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " emite un rugido gutural.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Reptil";
    }

    @Override
    public Cocodrilo copia() {
        Cocodrilo copia = new Cocodrilo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTemperaturaCorporal());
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
    public void caminar() {
        if (gastarEnergia(COSTO_CAMINAR)) {
            System.out.println(getNombre() + " está caminando.");
        }
    }

    @Override
    public void bucear() {
        if (gastarEnergia(COSTO_BUCEAR)) {
            System.out.println(getNombre() + " está buceando.");
        }
    }
}