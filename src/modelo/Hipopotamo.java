package modelo;

import contratos.Caminante;
import contratos.Nadador;

public class Hipopotamo extends Mamifero implements Caminante, Nadador {

    public Hipopotamo(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " emite un bufido profundo.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }

    @Override
    public Hipopotamo copia() {
        Hipopotamo copia = new Hipopotamo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }

    @Override
    public void caminar() {
        if (gastarEnergia(COSTO_CAMINAR)) {
            System.out.println(getNombre() + " está caminando.");
        }
    }

    @Override
    public void nadar() {
        if (gastarEnergia(COSTO_NADAR)) {
            System.out.println(getNombre() + " está nadando.");
        }
    }
}