package modelo;

import contratos.Caminante;
import contratos.Nadador;
import contratos.Trepador;
import contratos.Corredor;

public class Jaguar extends Mamifero implements Caminante, Nadador, Trepador, Corredor {

    public Jaguar(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " emite un rugido.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }

    @Override
    public Jaguar copia() {
        Jaguar copia = new Jaguar(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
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

    @Override
    public void trepar() {
        if (gastarEnergia(COSTO_TREPAR)) {
            System.out.println(getNombre() + " está trepando.");
        }
    }

    @Override
    public void correr() {
        if (gastarEnergia(COSTO_CORRER)) {
            System.out.println(getNombre() + " está corriendo.");
        }
    }
}