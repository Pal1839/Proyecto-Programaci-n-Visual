import java.io.Serializable;
import java.util.Scanner;

public class tft{

    static class Objeto implements Serializable {
        String nombre;
        int dañoBase; //el daño base inicial siempre será 50
        String calidad;
        /* 5 tipos de calidad aleatoriamente (probabilidades no equitativas)
        1. Horrible: -20 de daño --> 30 (15%)
        2. Malo: -10 de daño --> 40 (20%)
        3. Normal: +0 de daño --> 50 (30%)
        4. Bueno: +10 de daño -- 60 (20%)
        5. Extraordinario: +20 de daño --> 70 (15%)
         */
    }

    static class Campeon implements Serializable{
        int id;
        String nombre;
        String rol;
        int nivel;
        int vida;
        int dañoBase;
        int habilidadEspecial;
        int cantidadObjetos;
        Objeto[] objetos;
    }

    public static int leerEntero (Scanner sc, String prompt){
        int x;      
        
        System.out.print(prompt);
        while (!sc.hasNextInt()){
            System.out.println("Introduce un entero");
        }
        x = sc.nextInt();
            sc.nextLine();        
        return x;
    }
    
    public static int leerEnteroEnRango(Scanner sc, String prompt, int min, int max) {
        int x;
        do {
            System.out.print(prompt);
            while (!sc.hasNextInt()) {
                System.out.println("Error: Introduce un entero válido");
                sc.next();
            }
            x = sc.nextInt();
            sc.nextLine();
        } while (x < min || x > max);

        return x;
    }
    
    public static double leerDoubleEnRango(Scanner sc, String prompt, double min, double max) {
        double x;
        do {
            System.out.print(prompt);
            while (!sc.hasNextDouble()) {
                System.out.println("Introduce un número real");
                sc.next();
            }
            x = sc.nextDouble();
            sc.nextLine();
        } while (x < min || x > max);

        return x;
    }
    
    public static void mostrarMenu (){
       System.out.println("\n===STATS MANAGER===");
            System.out.println("1. Generar campeón");
            System.out.println("2. Subir nivel campeón");
            System.out.println("3. Modificar campeón");
            System.out.println("4. Buscar campeón");
            System.out.println("5. Eliminar campeón");
            System.out.println("6. Equipar objeto");
            System.out.println("7. Eliminar objeto");
            System.out.println("8. Mostrar equipos");
            System.out.println("9. Empezar combate");
            System.out.println("10. Reiniciar equipos");
            System.out.println("11. Guardar equipo en archivo binario");
            System.out.println("12. Cargar equipo desde archivo binario");
            System.out.println("13. Guardar nombre de campeón en archivo de texto");
            System.out.println("14. Mostrar nombre de campeón desde archivo de texto");
            System.out.println("15. Salir del juego");            
            
    }

    public static void main(String[] args) {
        
        final int MAX_CAMPEONES = 5;
        final int MAX_OBJETOS = 3;
        int opcion;
        Campeon [] equipoRojo = new Campeon[MAX_CAMPEONES];
        Campeon [] equipoAzul = new Campeon[MAX_CAMPEONES];

        Scanner sc = new Scanner (System.in);

        for (int i = 0; i < equipoRojo.length; i++){
            equipoRojo[i] = new Campeon();
        } 

        for(int i = 0; i < equipoAzul.length; i++){
            equipoAzul[i] = new Campeon();
        }

        do{
            mostrarMenu();
            opcion = leerEnteroEnRango(sc, "¿Qué quieres hacer ahora?", 1, 15);
        
            switch (opcion) {
                case 1:
                    //Creación del campeón

                    break;
                
                case 2:
                    //Sube 1 nivel el campeón seleccionado

                    break;

                case 3:
                    //Indicar equipos y pos. y modificar atributos de campeón

                    break;

                case 4:
                    //Seleccionar un equipo e introducir nombre, muestra pos. y atributos

                    break;

                case 5:
                    //Indicar equipo y pos. y eliminar dicho campeón

                    break;

                case 6:
                    //Indicar equipo y pos., dar SOLO nombre de objeto, atributos aleatorios (orden alf.)

                    break;
                
                case 7:
                    //Indicar equipo, id. y nombre a eliminar

                    break;

                case 8:
                    //Muestra ambos equipos con campeones (todo) + objetos (todo)

                    break;

                case 9:
                    //Simulación de batalla por turnos
                    
                    break;

                case 10:
                    //Elimina todos los campeones y objetos de los 2 equipos

                    break;

                case 11:
                    //Almacenar cada equipo en su respectivo archivo binario

                    break;

                case 12:
                    //Cargar cada equipo de su respectivo archivo binario

                    break;

                case 13:
                    //Guardar SOLO nombres de todos los campeones generados

                    break;

                case 14:
                    //Muestra SOLO los nombres almacenados de campeones

                    break;

                case 15:
                    //salir de la partida
                    System.out.println("¡Hasta la próxima!");
                
                default:
                    System.out.println("Introduce una opción válida entre 1 y 15");
                    break;
            }
        } while (opcion != 15);

    }

}