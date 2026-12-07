package modelo;

import contratos.Caminante;
import contratos.Trepador;
import contratos.Corredor;

public class Lagarto extends Reptil implements Caminante, Trepador, Corredor {

    public Lagarto(int id, String nombre, int edad, double peso, int energia, String habitat, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, temperaturaCorporal);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " emite un siseo.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Reptil";
    }

    @Override
    public Lagarto copia() {
        Lagarto copia = new Lagarto(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTemperaturaCorporal());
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