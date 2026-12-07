package app;
import servicios.ParqueFauna;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ParqueFauna pFauna = new ParqueFauna();

    public static void main(String[] args) {
        int opcion;

        do{
            mostrarMenu();
            opcion = leerEntero("Ingrese una opcion: ");

            if(opcion == 0){
                System.out.println(" Selecionó salir del Sistema de gestión de un parque de fauna");
                System.out.println("Saliendo.....................................................");
            }
            try{
                switch (opcion){
                    case 1: break;
                    case 2: break;
                    case 3: break;
                    case 4: break;
                    case 5: break;
                    case 6: break;
                    case 7: break;
                    case 8: break;
                    case 9: break;
                    case 10: break;
                    case 11: break;
                    case 12: break;
                    case 13: break;
                    case 14: break;
                    case 15: break;
                    default: break;
                }
            }catch(IllegalArgumentException e){
                System.out.println("Error de validación "+e.getMessage());
            }catch(Exception e){
                System.out.println("Se produjo un error "+e.getMessage());
            }
        }while(true);
    }

    private static void mostrarMenu(){
        System.out.println("\n=========== SISTEMA PARQUE DE FAUNA ===========");
        System.out.println(" 1. Registrar animal");
        System.out.println(" 2. Mostrar todos los animales");
        System.out.println(" 3. Buscar animal por ID");
        System.out.println(" 4. Buscar animal por nombre");
        System.out.println(" 5. Modificar información de un animal");
        System.out.println(" 6. Eliminar animal");
        System.out.println(" 7. Escuchar sonidos");
        System.out.println(" 8. Clasificar animales por tipo");
        System.out.println(" 9. Clasificar animales por capacidad");
        System.out.println("10. Ejecutar actividad de un animal");
        System.out.println("11. Alimentar animal");
        System.out.println("12. Permitir descansar a un animal");
        System.out.println("13. Duplicar animal");
        System.out.println("14. Mostrar animales con varias capacidades");
        System.out.println("15. Mostrar estadísticas");
        System.out.println(" 0. Salir");
    }

    private static int leerEntero(String mensaje){
        while(true){
            try{
                System.out.print(mensaje);
                return  Integer.parseInt(sc.nextLine().trim());
            }catch(NumberFormatException e){
                System.out.println("El valor ingresado no es válido. Intente nuevamente.");
            }
        }
    }
    private static double leerDouble(String mensaje){
        while(true){
            try{
                System.out.print(mensaje);
                return  Double.parseDouble(sc.nextLine().trim());
            }catch(NumberFormatException e){
                System.out.println("El valor ingreado no es válido. Intente nuevamente.");
            }
        }
    }
    private static String leerString(String mensaje){
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }


}
