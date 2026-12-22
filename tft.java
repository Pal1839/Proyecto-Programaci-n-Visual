import java.io.BufferedWriter;
import java.io.EOFException;
import java.io.IOException;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.ObjectInputStream;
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

    public static void buscarCampeon (Scanner sc, Campeon [] c, int tope){
        //Declaramos la string a buscar, el índice para recorrer el array y la condición de encontrado
        String campeon;
        int i = 0;
        boolean busca = false;

        //Petición del campeón por scanner
        System.out.print("¿Qué campeón quieres buscar? -> ");
        campeon = sc.next();

        //Búsqueda con índice pero con while para interrumpir la búsqueda
        while (i < tope && busca == false){
            if (c[i].nombre.equals(campeon)){
                System.out.println("Este es el campeón que buscas:");
                System.out.println("ID: " + c[i].id + ", Nombre: " + 
                c[i].nombre + ", Rol: " + c[i].rol + ", Nivel: " +
                c[i].nivel + ", Vida: " + c[i].vida + ", Daño base: " + 
                c[i].dañoBase + ", Habilidad especial: " + c[i].habilidadEspecial);
                busca = true;
            }
            i++;
        }
        if(busca == false){
            System.out.println("No hemos encontrado a tu campeón. Inténtalo de nuevo.");
        }
    }

    public static int cargarEquipo (Campeon [] c, String archivoBinario){
        int tope = 0;
        try {
            ObjectInputStream flujo = new ObjectInputStream(new FileInputStream(archivoBinario));
            Campeon heroe = (Campeon)flujo.readObject(); 

            while(heroe != null){
                c[tope] = heroe;
                tope++;
                heroe = (Campeon)flujo.readObject();
            }
            flujo.close();

        } catch(EOFException eof){
            System.out.println("Fin del archivo");
        } catch (IOException e) {
            System.out.println("Error al leer el archivo");
        } catch (ClassNotFoundException ex){
            System.out.println("Se ha encontrado un objeto de una clase desconocida");
        }
        return tope;
    }

    public static void guardarNombreTXT (Campeon [] a, Campeon [] r, int topeAzul, int topeRojo, String nombreArchivo){
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo));
            for(int i = 0; i < topeAzul; i++){
                bw.write(a[i].nombre);
                bw.newLine();
            }
            for(int i = 0; i < topeRojo; i++){
                bw.write(r[i].nombre);
                bw.newLine();
            }
            
            bw.close();
        } catch (IOException e) {
            System.out.println("Se ha detectado algún error al escribir en el archivo");
        }
    }

    public static void mostrarMenu (){
       System.out.println("\n---MENÚ DE INVOCACIONES---");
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
        
        Campeon [] equipoRojo = new Campeon[MAX_CAMPEONES];
        Campeon [] equipoAzul = new Campeon[MAX_CAMPEONES];

        int opcion;
        int topeEquipoRojo = 0, topeEquipoAzul = 0; //Los inicializo a 0 para quitar errores
        //Los topes habrá que determinarlos según los metodos de creación del campeón y de los de carga de archivos. Se irán editando al eliminar y hacer cosas en general.
        
        String equipo;

        Scanner sc = new Scanner (System.in);

        for (int i = 0; i < equipoRojo.length; i++){
            equipoRojo[i] = new Campeon();
        } 

        for(int i = 0; i < equipoAzul.length; i++){
            equipoAzul[i] = new Campeon();
        }

        System.out.println("Videojuego TeamfightTactics del GRUPO P formado por "+
                            "Pablo Ascanio Carballo, " + 
                            "Paloma García Navas, " +
                            "Pablo Riquelme Vegas " +
                            "y Samuel Sanz Villar");
        System.out.println("----------------------------------------------------------------");

        do{
            mostrarMenu();
            opcion = leerEnteroEnRango(sc, "¿Qué quieres hacer ahora?", 1, 15);
        
            switch (opcion) {
                case 1:
                    //Creación del campeón
                    System.out.println("Introduce el equipo al que quieres añadir un campeón ->");
                        equipo = sc.next();
                    if(equipo.equalsIgnoreCase("rojo")){
                        //Método para equipoRojo
                    }
                    else if(equipo.equalsIgnoreCase("azul")){
                        //Método para equipo azul   
                    }            
                    else{
                        System.out.println("Introduce uno de los colores de equipo válidos (rojo o azul)");
                    }
                    break;

                case 2:
                    //Sube 1 nivel el campeón seleccionado

                    //Ifs para filtrar 1) Qué equipo se selecciona para mandar el array correspondiente
                    //y 2) para determinar si hay o no campeones generados

                    System.out.println("Introduce el equipo al que pertenece el campeón que debe subir de nivel ->");
                        equipo = sc.next();
                    if(equipo.equalsIgnoreCase("rojo")){
                        if(topeEquipoRojo == 0){
                            System.out.println("Aún no hay campeones en el equipo rojo." +
                                               " Genera alguno primero y vuelve a intentarlo");
                        }
                        else{
                           //Aquí va el método 
                        }
                    }
                    else if(equipo.equalsIgnoreCase("azul")){
                        if(topeEquipoAzul == 0){
                            System.out.println("Aún no hay campeones en el equipo azul." +
                                               " Genera alguno primero y vuelve a intentarlo");
                        }
                        else{
                            //Aquí va el método
                        }
                    }
                    else{
                        System.out.println("Introduce uno de los colores de equipo válidos (rojo o azul)");
                    }
                    break;

                case 3:
                    //Indicar equipos y pos. y modificar atributos de campeón

                    System.out.println("Introduce el equipo al que pertenece el campeón a modificar ->");
                        equipo = sc.next();
                    if(equipo.equalsIgnoreCase("rojo")){
                        if(topeEquipoRojo == 0){
                            System.out.println("Aún no hay campeones en el equipo rojo." +
                                               " Genera alguno primero y vuelve a intentarlo");
                        }
                        else{
                            //Aquí va el método
                        }
                    }
                    else if(equipo.equalsIgnoreCase("azul")){
                        if(topeEquipoAzul == 0){
                            System.out.println("Aún no hay campeones en el equipo azul." +
                                               " Genera alguno primero y vuelve a intentarlo");
                        }
                        else{
                            //Aquí va el método
                        }
                    }
                    else{
                        System.out.println("Introduce uno de los colores de equipo válidos (rojo o azul)");
                    }
                    break;

                case 4:
                    //Seleccionar un equipo e introducir nombre, muestra pos. y atributos
                    
                    System.out.println("Introduce el equipo en el que quieres buscar ->");
                        equipo = sc.next();
                    if(equipo.equalsIgnoreCase("rojo")){
                        if(topeEquipoRojo == 0){
                            System.out.println("Aún no hay campeones en el equipo rojo." +
                                               " Genera alguno primero y vuelve a intentarlo");
                        }
                        else{
                            //buscarCampeon(sc, equipoRojo, topeEquipoRojo);
                        }
                    }
                    else if(equipo.equalsIgnoreCase("azul")){
                        if(topeEquipoAzul == 0){
                            System.out.println("Aún no hay campeones en el equipo azul." +
                                               " Genera alguno primero y vuelve a intentarlo");
                        }
                        else{
                            //buscarCampeon(sc, equipoAzul, topeEquipoAzul);
                        }
                    }
                    else{
                        System.out.println("Introduce uno de los colores de equipo válidos (rojo o azul)");
                    }
                    break;

                case 5:
                    //Indicar equipo y pos. y eliminar dicho campeón. Eliminar también los objetos que tenga para que no pasen al siguiente que ocupe esa pos.
                    System.out.println("Introduce el equipo al que pertenece el campeón a eliminar ->");
                        equipo = sc.next();
                    if(equipo.equalsIgnoreCase("rojo")){
                        if(topeEquipoRojo == 0){
                            System.out.println("Aún no hay campeones en el equipo rojo." +
                                               " Genera alguno primero y vuelve a intentarlo");
                        }
                        else{
                            //Aquí va el método
                        }
                    }
                    else if(equipo.equalsIgnoreCase("azul")){
                        if(topeEquipoAzul == 0){
                            System.out.println("Aún no hay campeones en el equipo azul." +
                                               " Genera alguno primero y vuelve a intentarlo");
                        }
                        else{
                            //Aquí va el método
                        }
                    }
                    else{
                        System.out.println("Introduce uno de los colores de equipo válidos (rojo o azul)");
                    }
                    break;

                case 6:
                    //Indicar equipo y pos., dar SOLO nombre de objeto, atributos aleatorios (orden alf.)
                    System.out.println("Introduce el equipo al que pertenece el campeón al que quieres equipar un objeto ->");
                        equipo = sc.next();
                    if(equipo.equalsIgnoreCase("rojo")){
                        if(topeEquipoRojo == 0){
                            System.out.println("Aún no hay campeones en el equipo rojo." +
                                               " Genera alguno primero y vuelve a intentarlo");
                        }
                        else{
                            //Aquí va el método
                        }
                    }
                    else if(equipo.equalsIgnoreCase("azul")){
                        if(topeEquipoAzul == 0){
                            System.out.println("Aún no hay campeones en el equipo azul." +
                                               " Genera alguno primero y vuelve a intentarlo");
                        }
                        else{
                            //Aquí va el método
                        }
                    }
                    else{
                        System.out.println("Introduce uno de los colores de equipo válidos (rojo o azul)");
                    }
                    break;
                
                case 7:
                    //Indicar equipo, id. y nombre de objeto a eliminar
                    System.out.println("Introduce el equipo al que pertenece el campeón con el objeto a eliminar ->");
                        equipo = sc.next();
                    if(equipo.equalsIgnoreCase("rojo")){
                        if(topeEquipoRojo == 0){
                            System.out.println("Aún no hay campeones en el equipo rojo." +
                                               " Genera alguno primero y vuelve a intentarlo");
                        }
                        else{
                            //Aquí va el método
                        }
                    }
                    else if(equipo.equalsIgnoreCase("azul")){
                        if(topeEquipoAzul == 0){
                            System.out.println("Aún no hay campeones en el equipo azul." +
                                               " Genera alguno primero y vuelve a intentarlo");
                        }
                        else{
                            //Aquí va el método
                        }
                    }
                    else{
                        System.out.println("Introduce uno de los colores de equipo válidos (rojo o azul)");
                    }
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
                    //Almacenar cada equipo en su respectivo archivo binario desde el array

                    break;

                case 12:
                    //Cargar cada equipo en el array desde su respectivo archivo binario + valores a los topes

                    topeEquipoAzul = cargarEquipo(equipoAzul, "equipo_azul.dat");
                    topeEquipoRojo = cargarEquipo(equipoRojo, "equipo_rojo.dat");
                    break;

                case 13:
                    //Guardar SOLO nombres de todos los campeones generados
                    guardarNombreTXT(equipoAzul, equipoRojo, topeEquipoAzul, topeEquipoRojo, "nombre_campeones.txt");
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