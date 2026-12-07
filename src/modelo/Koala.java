package modelo;

import contratos.Trepador;
import contratos.Caminante;

public class Koala extends Mamifero implements Trepador, Caminante {

    public Koala(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " emite un gruñido ronco.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }

    @Override
    public Koala copia() {
        Koala copia = new Koala(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        copia.setCantidadAlimentos(getCantidadAlimentos());
        return copia;
    }

    @Override
    public void trepar() {
        if (gastarEnergia(COSTO_TREPAR)) {
            System.out.println(getNombre() + " está trepando.");
        }
    }

    @Override
    public void caminar() {
        if (gastarEnergia(COSTO_CAMINAR)) {
            System.out.println(getNombre() + " está caminando.");
        }
    }
}