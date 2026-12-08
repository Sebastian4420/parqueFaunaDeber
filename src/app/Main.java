package app;

import modelo.*;
import servicios.ParqueFauna;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);
    private static ParqueFauna parque = new ParqueFauna();

    private static final String[] TIPOS = {"Pato", "Águila", "Pingüino", "Tortuga terrestre", "Delfín", "Ganso", "Cisne", "Foca", "Elefante", "Murciélago", "Avestruz", "Tiburón", "Cocodrilo", "Hipopótamo", "Flamenco", "Perro", "Orca", "Pelícano", "Loro", "Lobo", "Lagarto", "Mono", "Jaguar", "Guepardo", "Koala", "Nutria", "Pulpo"};

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opción: ");
            switch (opcion) {
                case 1: registrarAnimal(); break;
                case 2: parque.mostrarTodos(); break;
                case 3: buscarPorId(); break;
                case 4: buscarPorNombre(); break;
                case 5: modificarAnimal(); break;
                case 6: eliminarAnimal(); break;
                case 7: parque.escucharSonidos(); break;
                case 8: parque.clasificarPorTipo(); break;
                case 9: menuCapacidades(); break;
                case 10: menuActividades(); break;
                case 11: alimentarAnimal(); break;
                case 12: descansarAnimal(); break;
                case 13: duplicarAnimal(); break;
                case 14: parque.mostrarVariasCapacidades(); break;
                case 15: parque.mostrarEstadisticas(); break;
                case 0: System.out.println("¡Hasta pronto!"); break;
                default: System.out.println("Opción inválida. Intenta de nuevo.");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("===== PARQUE DE FAUNA =====");
        System.out.println("1. Registrar animal");
        System.out.println("2. Mostrar todos los animales");
        System.out.println("3. Buscar animal por ID");
        System.out.println("4. Buscar animal por nombre");
        System.out.println("5. Modificar información de un animal");
        System.out.println("6. Eliminar animal");
        System.out.println("7. Escuchar sonidos");
        System.out.println("8. Clasificar animales por tipo");
        System.out.println("9. Clasificar animales por capacidad");
        System.out.println("10. Ejecutar actividad de un animal");
        System.out.println("11. Alimentar animal");
        System.out.println("12. Permitir descansar a un animal");
        System.out.println("13. Duplicar animal");
        System.out.println("14. Mostrar animales con varias capacidades");
        System.out.println("15. Mostrar estadísticas");
        System.out.println("0. Salir");
    }

    private static void menuCapacidades() {
        int op;
        do {
            System.out.println();
            System.out.println("--- Clasificar por capacidad ---");
            System.out.println("1. Voladores");
            System.out.println("2. Nadadores");
            System.out.println("3. Caminantes");
            System.out.println("4. Trepadores");
            System.out.println("5. Corredores");
            System.out.println("6. Buceadores");
            System.out.println("0. Regresar");
            op = leerEntero("Elige una opción: ");
            if (op >= 1 && op <= 6) {
                parque.mostrarPorCapacidad(op);
            } else if (op != 0) {
                System.out.println("Opción inválida.");
            }
        } while (op != 0);
    }

    private static void menuActividades() {
        int op;
        do {
            System.out.println();
            System.out.println("--- Ejecutar actividad ---");
            System.out.println("1. Volar");
            System.out.println("2. Nadar");
            System.out.println("3. Caminar");
            System.out.println("4. Trepar");
            System.out.println("5. Correr");
            System.out.println("6. Bucear");
            System.out.println("0. Regresar");
            op = leerEntero("Elige una opción: ");
            if (op >= 1 && op <= 6) {
                int id = leerEntero("ID del animal: ");
                parque.ejecutarActividad(id, op);
            } else if (op != 0) {
                System.out.println("Opción inválida.");
            }
        } while (op != 0);
    }

    private static void registrarAnimal() {
        System.out.println("Tipos de animal disponibles:");
        for (int i = 0; i < TIPOS.length; i++) {
            System.out.println((i + 1) + ". " + TIPOS[i]);
        }
        int tipo = leerEntero("Elige el tipo: ");
        if (tipo < 1 || tipo > TIPOS.length) {
            System.out.println("Tipo inválido.");
            return;
        }
        int id = leerEntero("ID: ");
        if (parque.existeId(id)) {
            System.out.println("Rechazado: ya existe un animal con el ID " + id + ".");
            return;
        }
        String nombre = leerTexto("Nombre: ");
        int edad = leerEntero("Edad: ");
        double peso = leerDecimal("Peso (kg): ");
        int energia = leerEntero("Energía (0-100): ");
        String habitat = leerTexto("Hábitat: ");

        try {
            Animal a = crearAnimal(tipo, id, nombre, edad, peso, energia, habitat);
            parque.registrar(a);
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
    }

    private static Animal crearAnimal(int tipo, int id, String nombre, int edad, double peso, int energia, String habitat) {
        switch (tipo) {
            case 1: return new Pato(id, nombre, edad, peso, energia, habitat);
            case 2: return new Aguila(id, nombre, edad, peso, energia, habitat);
            case 3: return new Pinguino(id, nombre, edad, peso, energia, habitat);
            case 4: return new TortugaTerrestre(id, nombre, edad, peso, energia, habitat);
            case 5: return new Delfin(id, nombre, edad, peso, energia, habitat);
            case 6: return new Ganso(id, nombre, edad, peso, energia, habitat);
            case 7: return new Cisne(id, nombre, edad, peso, energia, habitat);
            case 8: return new Foca(id, nombre, edad, peso, energia, habitat);
            case 9: return new Elefante(id, nombre, edad, peso, energia, habitat);
            case 10: return new Murcielago(id, nombre, edad, peso, energia, habitat);
            case 11: return new Avestruz(id, nombre, edad, peso, energia, habitat);
            case 12: return new Tiburon(id, nombre, edad, peso, energia, habitat);
            case 13: return new Cocodrilo(id, nombre, edad, peso, energia, habitat);
            case 14: return new Hipopotamo(id, nombre, edad, peso, energia, habitat);
            case 15: return new Flamenco(id, nombre, edad, peso, energia, habitat);
            case 16: return new Perro(id, nombre, edad, peso, energia, habitat);
            case 17: return new Orca(id, nombre, edad, peso, energia, habitat);
            case 18: return new Pelicano(id, nombre, edad, peso, energia, habitat);
            case 19: return new Loro(id, nombre, edad, peso, energia, habitat);
            case 20: return new Lobo(id, nombre, edad, peso, energia, habitat);
            case 21: return new Lagarto(id, nombre, edad, peso, energia, habitat);
            case 22: return new Mono(id, nombre, edad, peso, energia, habitat);
            case 23: return new Jaguar(id, nombre, edad, peso, energia, habitat);
            case 24: return new Guepardo(id, nombre, edad, peso, energia, habitat);
            case 25: return new Koala(id, nombre, edad, peso, energia, habitat);
            case 26: return new Nutria(id, nombre, edad, peso, energia, habitat);
            case 27: return new Pulpo(id, nombre, edad, peso, energia, habitat);
            default: return null;
        }
    }

    private static void buscarPorId() {
        int id = leerEntero("ID a buscar: ");
        Animal a = parque.buscarPorId(id);
        if (a == null) {
            System.out.println("No se encontró ningún animal con el ID " + id + ".");
        } else {
            a.mostrarInformacion();
        }
    }

    private static void buscarPorNombre() {
        String texto = leerTexto("Nombre a buscar: ");
        ArrayList<Animal> encontrados = parque.buscarPorNombre(texto);
        if (encontrados.isEmpty()) {
            System.out.println("No se encontró ningún animal con ese nombre.");
        } else {
            for (Animal a : encontrados) {
                a.mostrarInformacion();
            }
        }
    }

    private static void modificarAnimal() {
        int id = leerEntero("ID del animal a modificar: ");
        Animal a = parque.buscarPorId(id);
        if (a == null) {
            System.out.println("No se encontró ningún animal con el ID " + id + ".");
            return;
        }
        System.out.println("1. Nombre  2. Edad  3. Peso  4. Energía  5. Hábitat  0. Cancelar");
        int campo = leerEntero("¿Qué quieres modificar? ");
        try {
            switch (campo) {
                case 1: a.setNombre(leerTexto("Nuevo nombre: ")); break;
                case 2: a.setEdad(leerEntero("Nueva edad: ")); break;
                case 3: a.setPeso(leerDecimal("Nuevo peso: ")); break;
                case 4: a.setEnergia(leerEntero("Nueva energía: ")); break;
                case 5: a.setHabitat(leerTexto("Nuevo hábitat: ")); break;
                case 0: return;
                default: System.out.println("Opción inválida."); return;
            }
            System.out.println("Información modificada.");
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
    }

    private static void eliminarAnimal() {
        int id = leerEntero("ID del animal a eliminar: ");
        if (parque.eliminar(id)) {
            System.out.println("Animal eliminado.");
        } else {
            System.out.println("No se encontró ningún animal con el ID " + id + ".");
        }
    }

    private static void alimentarAnimal() {
        int id = leerEntero("ID del animal: ");
        System.out.println("1. Alimentación normal (+20)  2. Alimentar con cantidad (+5 por unidad)");
        int tipo = leerEntero("Elige: ");
        if (tipo == 1) {
            parque.alimentar(id, 0);
        } else if (tipo == 2) {
            int cantidad = leerEntero("Cantidad de unidades: ");
            if (cantidad <= 0) {
                System.out.println("La cantidad debe ser mayor que cero.");
            } else {
                parque.alimentar(id, cantidad);
            }
        } else {
            System.out.println("Opción inválida.");
        }
    }

    private static void descansarAnimal() {
        int id = leerEntero("ID del animal: ");
        System.out.println("1. Descanso normal (+10)  2. Descansar por minutos (+1 por minuto)");
        int tipo = leerEntero("Elige: ");
        if (tipo == 1) {
            parque.descansar(id, 0);
        } else if (tipo == 2) {
            int minutos = leerEntero("Minutos: ");
            if (minutos <= 0) {
                System.out.println("Los minutos deben ser mayores que cero.");
            } else {
                parque.descansar(id, minutos);
            }
        } else {
            System.out.println("Opción inválida.");
        }
    }

    private static void duplicarAnimal() {
        int id = leerEntero("ID del animal a duplicar: ");
        parque.duplicar(id);
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar un número entero.");
            }
        }
    }

    private static double leerDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim().replace(",", ".");
            try {
                return Double.parseDouble(linea);
            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar un número (ejemplo: 12.5).");
            }
        }
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }
}
