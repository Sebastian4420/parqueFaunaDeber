package modelo;

public abstract class Invertebrado extends Animal {

    private String tipoCuerpo;

    public Invertebrado(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoCuerpo) {
        super(id, nombre, edad, peso, energia, habitat);
        setTipoCuerpo(tipoCuerpo);
    }

    public String getTipoCuerpo() { return tipoCuerpo; }

    public void setTipoCuerpo(String tipoCuerpo) {
        if (tipoCuerpo == null || tipoCuerpo.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de cuerpo no puede estar vacío.");
        }
        this.tipoCuerpo = tipoCuerpo;
    }

    @Override
    public String obtenerTipoAnimal() { return "Invertebrado"; }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("   Tipo de cuerpo: " + tipoCuerpo);
    }
}
