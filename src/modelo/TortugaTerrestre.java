package modelo;

import contratos.Caminante;

public class TortugaTerrestre extends Reptil implements Caminante {

    public TortugaTerrestre(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 25.0);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " (TortugaTerrestre) dice: Sss (resopla)");
    }

    @Override
    public void caminar() {
        if (gastarEnergia(COSTO_CAMINAR)) {
            System.out.println(getNombre() + " camina. Energía: " + getEnergia());
        }
    }

    @Override
    public TortugaTerrestre copia() {
        TortugaTerrestre c = new TortugaTerrestre(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat());
        c.setTemperaturaCorporal(getTemperaturaCorporal());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}
