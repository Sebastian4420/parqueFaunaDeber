package servicios;

import contratos.Buceador;
import contratos.Caminante;
import contratos.Corredor;
import contratos.Nadador;
import contratos.Trepador;
import contratos.Volador;
import modelo.Animal;

import java.util.ArrayList;
import java.util.HashMap;

public class ParqueFauna {

    private ArrayList<Animal> animales = new ArrayList<>();
    private HashMap<Integer, Animal> animalesPorId = new HashMap<>();

    private ArrayList<Volador> voladores = new ArrayList<>();
    private ArrayList<Nadador> nadadores = new ArrayList<>();
    private ArrayList<Caminante> caminantes = new ArrayList<>();
    private ArrayList<Trepador> trepadores = new ArrayList<>();
    private ArrayList<Corredor> corredores = new ArrayList<>();
    private ArrayList<Buceador> buceadores = new ArrayList<>();

    public boolean existeId(int id) {
        return animalesPorId.containsKey(id);
    }

    public boolean registrar(Animal a) {
        if (existeId(a.getId())) {
            System.out.println("Rechazado: ya existe un animal con el ID " + a.getId() + ".");
            return false;
        }
        animales.add(a);
        animalesPorId.put(a.getId(), a);

        if (a instanceof Volador) {
            voladores.add((Volador) a);
        }
        if (a instanceof Nadador) {
            nadadores.add((Nadador) a);
        }
        if (a instanceof Caminante) {
            caminantes.add((Caminante) a);
        }
        if (a instanceof Trepador) {
            trepadores.add((Trepador) a);
        }
        if (a instanceof Corredor) {
            corredores.add((Corredor) a);
        }
        if (a instanceof Buceador) {
            buceadores.add((Buceador) a);
        }
        System.out.println("Registro exitoso: " + a.getNombre() + " (ID " + a.getId() + ").");
        return true;
    }

    public Animal buscarPorId(int id) {
        return animalesPorId.get(id);
    }

    public ArrayList<Animal> buscarPorNombre(String texto) {
        ArrayList<Animal> encontrados = new ArrayList<>();
        for (Animal a : animales) {
            if (a.getNombre().toLowerCase().contains(texto.toLowerCase())) {
                encontrados.add(a);
            }
        }
        return encontrados;
    }

    public boolean eliminar(int id) {
        Animal a = animalesPorId.get(id);
        if (a == null) {
            return false;
        }
        animales.remove(a);
        animalesPorId.remove(id);
        if (a instanceof Volador) {
            voladores.remove((Volador) a);
        }
        if (a instanceof Nadador) {
            nadadores.remove((Nadador) a);
        }
        if (a instanceof Caminante) {
            caminantes.remove((Caminante) a);
        }
        if (a instanceof Trepador) {
            trepadores.remove((Trepador) a);
        }
        if (a instanceof Corredor) {
            corredores.remove((Corredor) a);
        }
        if (a instanceof Buceador) {
            buceadores.remove((Buceador) a);
        }
        return true;
    }

    public void mostrarTodos() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (Animal a : animales) {
            a.mostrarInformacion();
        }
    }

    public void escucharSonidos() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (Animal a : animales) {
            a.emitirSonido();
        }
    }

    public void clasificarPorTipo() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        String[] tipos = {"Mamífero", "Ave", "Reptil", "Pez", "Invertebrado"};
        for (String tipo : tipos) {
            System.out.println("--- " + tipo + " ---");
            boolean hay = false;
            for (Animal a : animales) {
                if (a.obtenerTipoAnimal().equals(tipo)) {
                    System.out.println("   " + a.getId() + " - " + a.getNombre()
                            + " (" + a.getClass().getSimpleName() + ")");
                    hay = true;
                }
            }
            if (!hay) {
                System.out.println("   (ninguno)");
            }
        }
    }

    public void mostrarPorCapacidad(int opcion) {
        switch (opcion) {
            case 1: mostrarLista("Voladores", voladores); break;
            case 2: mostrarLista("Nadadores", nadadores); break;
            case 3: mostrarLista("Caminantes", caminantes); break;
            case 4: mostrarLista("Trepadores", trepadores); break;
            case 5: mostrarLista("Corredores", corredores); break;
            case 6: mostrarLista("Buceadores", buceadores); break;
            default: System.out.println("Opción inválida.");
        }
    }

    private void mostrarLista(String titulo, ArrayList<?> lista) {
        System.out.println("--- " + titulo + " (" + lista.size() + ") ---");
        if (lista.isEmpty()) {
            System.out.println("   (ninguno)");
            return;
        }
        for (Object o : lista) {
            Animal a = (Animal) o;
            a.mostrarInformacion();
        }
    }

    public int contarCapacidades(Animal a) {
        int total = 0;
        if (a instanceof Volador) total++;
        if (a instanceof Nadador) total++;
        if (a instanceof Caminante) total++;
        if (a instanceof Trepador) total++;
        if (a instanceof Corredor) total++;
        if (a instanceof Buceador) total++;
        return total;
    }

    public void mostrarVariasCapacidades() {
        boolean hay = false;
        for (Animal a : animales) {
            int cantidad = contarCapacidades(a);
            if (cantidad >= 2) {
                System.out.println(a.getId() + " - " + a.getNombre() + " ("
                        + a.getClass().getSimpleName() + ") tiene " + cantidad + " capacidades.");
                hay = true;
            }
        }
        if (!hay) {
            System.out.println("No hay animales con varias capacidades.");
        }
    }

    public void ejecutarActividad(int id, int actividad) {
        Animal a = buscarPorId(id);
        if (a == null) {
            System.out.println("No existe un animal con el ID " + id + ".");
            return;
        }
        switch (actividad) {
            case 1:
                if (a instanceof Volador) ((Volador) a).volar();
                else noSoporta(a, "volar");
                break;
            case 2:
                if (a instanceof Nadador) ((Nadador) a).nadar();
                else noSoporta(a, "nadar");
                break;
            case 3:
                if (a instanceof Caminante) ((Caminante) a).caminar();
                else noSoporta(a, "caminar");
                break;
            case 4:
                if (a instanceof Trepador) ((Trepador) a).trepar();
                else noSoporta(a, "trepar");
                break;
            case 5:
                if (a instanceof Corredor) ((Corredor) a).correr();
                else noSoporta(a, "correr");
                break;
            case 6:
                if (a instanceof Buceador) ((Buceador) a).bucear();
                else noSoporta(a, "bucear");
                break;
            default:
                System.out.println("Opción inválida.");
        }
    }

    private void noSoporta(Animal a, String actividad) {
        System.out.println("Capacidad no soportada: " + a.getNombre() + " ("
                + a.getClass().getSimpleName() + ") no puede " + actividad + ".");
    }

    public void alimentar(int id, int cantidad) {
        Animal a = buscarPorId(id);
        if (a == null) {
            System.out.println("No existe un animal con el ID " + id + ".");
            return;
        }
        if (cantidad == 0) {
            a.alimentar();
        } else {
            a.alimentar(cantidad);
        }
    }

    public void descansar(int id, int minutos) {
        Animal a = buscarPorId(id);
        if (a == null) {
            System.out.println("No existe un animal con el ID " + id + ".");
            return;
        }
        if (minutos == 0) {
            a.descansar();
        } else {
            a.descansar(minutos);
        }
    }

    public void duplicar(int id) {
        Animal original = buscarPorId(id);
        if (original == null) {
            System.out.println("No existe un animal con el ID " + id + ".");
            return;
        }
        Animal copia = original.copia();
        copia.setId(generarIdNuevo());
        registrar(copia);
    }

    private int generarIdNuevo() {
        int id = 1;
        while (existeId(id)) {
            id++;
        }
        return id;
    }

    public void mostrarEstadisticas() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados, no hay estadísticas.");
            return;
        }
        System.out.println("===== ESTADÍSTICAS =====");
        System.out.println("Total de animales: " + animales.size());

        HashMap<String, Integer> porTipo = new HashMap<>();
        for (Animal a : animales) {
            String tipo = a.obtenerTipoAnimal();
            porTipo.put(tipo, porTipo.getOrDefault(tipo, 0) + 1);
        }
        System.out.println("Por tipo:");
        for (String tipo : porTipo.keySet()) {
            System.out.println("   " + tipo + ": " + porTipo.get(tipo));
        }

        System.out.println("Por capacidad:");
        System.out.println("   Voladores: " + voladores.size());
        System.out.println("   Nadadores: " + nadadores.size());
        System.out.println("   Caminantes: " + caminantes.size());
        System.out.println("   Trepadores: " + trepadores.size());
        System.out.println("   Corredores: " + corredores.size());
        System.out.println("   Buceadores: " + buceadores.size());
        int con1 = 0, con2 = 0, con3omas = 0;
        double sumaEdad = 0, sumaPeso = 0, sumaEnergia = 0;
        int totalAlimentaciones = 0;
        int energiaBaja = 0;
        Animal masPesado = animales.get(0);
        Animal masViejo = animales.get(0);

        for (Animal a : animales) {
            int caps = contarCapacidades(a);
            if (caps == 1) con1++;
            else if (caps == 2) con2++;
            else if (caps >= 3) con3omas++;

            sumaEdad += a.getEdad();
            sumaPeso += a.getPeso();
            sumaEnergia += a.getEnergia();
            totalAlimentaciones += a.getCantidadAlimentos();
            if (a.getEnergia() < 20) energiaBaja++;
            if (a.getPeso() > masPesado.getPeso()) masPesado = a;
            if (a.getEdad() > masViejo.getEdad()) masViejo = a;
        }

        System.out.println("Con una capacidad: " + con1);
        System.out.println("Con dos capacidades: " + con2);
        System.out.println("Con tres o más capacidades: " + con3omas);
        System.out.println("Promedio de edad: " + String.format("%.2f", sumaEdad / animales.size()));
        System.out.println("Promedio de peso: " + String.format("%.2f", sumaPeso / animales.size()) + " kg");
        System.out.println("Promedio de energía: " + String.format("%.2f", sumaEnergia / animales.size()));
        System.out.println("Animal de mayor peso: " + masPesado.getNombre() + " (" + masPesado.getPeso() + " kg)");
        System.out.println("Animal de mayor edad: " + masViejo.getNombre() + " (" + masViejo.getEdad() + " años)");
        System.out.println("Animales con energía inferior a 20: " + energiaBaja);
        System.out.println("Total de alimentaciones: " + totalAlimentaciones);
    }
}
