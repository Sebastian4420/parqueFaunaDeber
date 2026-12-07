package modelo;

import contratos.Volador;
import contratos.Nadador;
import contratos.Caminante;

public class Flamenco extends Ave implements Volador, Nadador, Caminante {

    public Flamenco(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " emite un graznido nasal.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Ave";
    }

    @Override
    public Flamenco copia() {
        Flamenco copia = new Flamenco(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }

    @Override
    public void volar() {
        if (gastarEnergia(COSTO_VOLAR)) {
            System.out.println(getNombre() + " está volando.");
        }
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
}