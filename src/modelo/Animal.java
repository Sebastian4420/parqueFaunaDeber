package modelo;

public abstract class Animal {

    protected static final int COSTO_VOLAR = 15;
    protected static final int COSTO_NADAR = 10;
    protected static final int COSTO_CAMINAR = 5;
    protected static final int COSTO_TREPAR = 12;
    protected static final int COSTO_CORRER = 20;
    protected static final int COSTO_BUCEAR = 18;

    private int id;
    private String nombre;
    private int edad;
    private double peso;
    private int energia;
    private String habitat;
    private int cantidadAlimentos;

    public Animal(int id, String nombre, int edad, double peso, int energia, String habitat) {
        setId(id);
        setNombre(nombre);
        setEdad(edad);
        setPeso(peso);
        setEnergia(energia);
        setHabitat(habitat);
        this.cantidadAlimentos = 0;
    }

    public abstract void emitirSonido();

    public abstract String obtenerTipoAnimal();

    public abstract Animal copia();

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getPeso() {
        return peso;
    }

    public int getEnergia() {
        return energia;
    }

    public String getHabitat() {
        return habitat;
    }

    public int getCantidadAlimentos() {
        return cantidadAlimentos;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }
        this.id = id;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public void setEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        this.edad = edad;
    }

    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor que cero.");
        }
        this.peso = peso;
    }

    public void setEnergia(int energia) {
        if (energia < 0 || energia > 100) {
            throw new IllegalArgumentException("La energía debe estar entre 0 y 100.");
        }
        this.energia = energia;
    }

    public void setHabitat(String habitat) {
        if (habitat == null || habitat.trim().isEmpty()) {
            throw new IllegalArgumentException("El hábitat no puede estar vacío.");
        }
        this.habitat = habitat.trim();
    }

    public void setCantidadAlimentos(int cantidadAlimentos) {
        if (cantidadAlimentos < 0) {
            throw new IllegalArgumentException("La cantidad de alimentos no puede ser negativa.");
        }
        this.cantidadAlimentos = cantidadAlimentos;
    }

    public void mostrarInformacion() {
        System.out.println("ID: " + id
                + " | " + getClass().getSimpleName()
                + " | Nombre: " + nombre
                + " | Tipo: " + obtenerTipoAnimal());
        System.out.println("   Edad: " + edad
                + " | Peso: " + peso + " kg"
                + " | Energía: " + energia
                + " | Hábitat: " + habitat
                + " | Alimentaciones: " + cantidadAlimentos);
    }

    public void descansar() {
        energia = Math.min(100, energia + 10);
        System.out.println(nombre + " descansó. Energía: " + energia);
    }

    public void descansar(int minutos) {
        if (minutos <= 0) {
            System.out.println("Los minutos deben ser mayores que cero.");
            return;
        }
        energia = Math.min(100, energia + minutos);
        System.out.println(nombre + " descansó " + minutos + " minutos. Energía: " + energia);
    }

    public void alimentar() {
        energia = Math.min(100, energia + 20);
        cantidadAlimentos++;
        System.out.println(nombre + " fue alimentado. Energía: " + energia);
    }

    public void alimentar(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor que cero.");
            return;
        }
        energia = Math.min(100, energia + 5 * cantidad);
        cantidadAlimentos++;
        System.out.println(nombre + " recibió " + cantidad + " unidades de alimento. Energía: " + energia);
    }

    protected boolean gastarEnergia(int costo) {
        if (energia < costo) {
            System.out.println("Energía insuficiente: " + nombre + " tiene " + energia
                    + " y la actividad necesita " + costo + ".");
            return false;
        }
        energia = energia - costo;
        return true;
    }
}
