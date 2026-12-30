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

        /* El método crea la variabl en la que guardar la entrada por teclado.
        El bucle while permite distinguir si se ha introducido un entero o no y envía un mensaje si no ha sido así
        */
        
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

        //TODO: explicar el método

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

        //LEER ---> Este habrá que ver si lo usamos o no (que no tiene pinta) para ver si quitarlo. Si se deja hay que explicarlo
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

    public static boolean tomaDecision(Scanner sc, String prompt) {

        //TODO: explicar el método

        String decision;

        do {
            System.out.println(prompt + " (S/N) -> ");
            decision = sc.nextLine().trim();
        } while (!decision.equalsIgnoreCase("s") && !decision.equalsIgnoreCase("n"));

        return decision.equalsIgnoreCase("s");
    }

    public static Campeon[] filtrarEquipo (Scanner sc, Campeon [] r, Campeon [] a, int topeEquipoAzul, int topeEquipoRojo){

        //TODO: explicar el método
        
        System.out.println("Introduce el equipo en el que quieres trabajar ->");
            String e = sc.nextLine();
        while (!e.equalsIgnoreCase("rojo") && !e.equalsIgnoreCase("azul")){
            System.out.print("Introduce uno de los equipos válidos (rojo o azul) -> ");
            e = sc.nextLine();
        }
        if(e.equalsIgnoreCase("rojo")){
            return r;
        }
        else{
            return a;
        }
    }

    public static void ordenarAlfabetico (Objeto [] o, int cantObj){

        /* 
        Con el doble bucle for se recorren todas las posiciones del array objeto y se comparan con i+n (hasta el límite) en el bucle de j.
        Con '.compareToIgnoreCase()' vemos cuál tiene más valor alfabéticamente y podemos diferenciar cuál va primero y cuál después sin tener en cuenta mayúsculas o minúsculas
        La variable temp permite almacenar el objeto que aparece antes en el array para poder asignarlo a o[j]
        */ 

        for (int i = 0; i < cantObj - 1; i++) {
            for (int j = i + 1; j < cantObj; j++) {
                if (o[i].nombre != null && o[j].nombre != null && o[i].nombre.compareToIgnoreCase(o[j].nombre) > 0) {
                    Objeto temp = o[i];
                    o[i] = o[j];
                    o[j] = temp;
                }
            }
        }
    }

    public static int buscarObjeto (Scanner sc, String prompt, Campeon [] c, int pos){
        //Declaramos la string a buscar, el índice para recorrer el array, la condición de encontrado y una variable que almacenará la pos del objeto a buscar para devolverla
        String objeto;
        int i = 0;
        boolean busca = false;

        //Petición del campeón por scanner
        System.out.print(prompt);
        objeto = sc.nextLine();

        //Búsqueda con índice pero con while para interrumpir la búsqueda
        while (i < c[pos].cantidadObjetos && busca == false){
            if (c[pos].objetos[i].nombre.equalsIgnoreCase(objeto)){
                busca = true;
            }
            else{
                i++;
            }
        }
        if(busca == false){
            System.out.println("No hemos encontrado el objeto que buscas. Inténtalo de nuevo.");
            i = -1;
        }
        return i;
    }

    public static int generarCampeon (Scanner sc, Campeon [] c, int tope){

        //TODO: explicar el método

        String rol;    
        c[tope].id = tope;    
        System.out.print("Introduce el nombre de tu campeón -> ");
        c[tope].nombre = sc.nextLine();
        System.out.print("Introduce el rol de " + c[tope].nombre + " (asesino, tanque, mago, soporte o luchador) -> ");
        rol = sc.nextLine();
        while(!rol.equalsIgnoreCase("asesino") && 
           !rol.equalsIgnoreCase("tanque") &&
           !rol.equalsIgnoreCase("mago") && 
           !rol.equalsIgnoreCase("soporte") && 
           !rol.equalsIgnoreCase("luchador")){

            System.out.print("Introduce un rol válido -> ");
            rol = sc.nextLine();

        }
        c[tope].objetos = new Objeto[3];
        c[tope].rol = rol;
        c[tope].nivel = 1;
        if(tomaDecision(sc, "¿Quieres introducir manualmente el resto de atributos el Campeón? (en su defecto, serán generados aleatoriamente) ")){
            c[tope].vida = leerEnteroEnRango(sc, "Introduce un valor de vida para " + c[tope].nombre + " -> ", 700, 1000);
            c[tope].dañoBase = leerEnteroEnRango(sc, "Introduce un valor de daño base para " + c[tope].nombre + " -> ", 100, 150);
            c[tope].habilidadEspecial = leerEnteroEnRango(sc, "Introduce un valor de habilidad para " + c[tope].nombre + " -> ", 150, 200);
        }
        else{
            c[tope].vida = (int) (Math.random()*(1000 - 700 + 1)) + 700;
            c[tope].dañoBase = (int) (Math.random()*(150 - 100 + 1)) + 100;
            c[tope].habilidadEspecial = (int) (Math.random()*(200 - 150 + 1)) + 150;
        }
        return ++tope;
    }

    public static void subirNivel (Scanner sc, Campeon [] c, int tope){

        //Se lee un número de entrada desde teclado que equivale al id del Campeón y se incrementa su variable 'nivel' en 1

        int pos = leerEnteroEnRango(sc, "Indica la posición que ocupa el Campeón que quieres que suba de nivel", 0, tope - 1);
        c[pos].nivel += 1;
    }

    public static void modificarCampeon (Scanner sc, Campeon [] c, int tope){

        String newRol;
        
        int pos = leerEnteroEnRango(sc, "Indica la posición que ocupa el Campeón que quieres modificar", 0, tope - 1);
        if(tomaDecision(sc, "¿Quieres modificar el nombre? ")){
            System.out.println("Introduce el nuevo nombre del Campeón -> ");
            c[pos].nombre = sc.nextLine();
        }
        if(tomaDecision(sc, "¿Quieres modificar el rol? ")){
            System.out.println("Introduce el nuevo rol del Campeón (asesino, tanque, mago, soporte o luchador) -> ");
            newRol = sc.nextLine();
            while(!newRol.equalsIgnoreCase("asesino") && 
                  !newRol.equalsIgnoreCase("tanque") &&
                  !newRol.equalsIgnoreCase("mago") && 
                  !newRol.equalsIgnoreCase("soporte") && 
                  !newRol.equalsIgnoreCase("luchador")){

                System.out.print("Introduce un rol válido -> ");
                newRol = sc.nextLine();
            }
            c[pos].rol = newRol;
        }
        if(tomaDecision(sc, "¿Quieres modificar su vida? ")){
            c[pos].vida = leerEntero(sc, "Introduce el nuevo valor de vida del Campeón -> ");
        }
        if(tomaDecision(sc, "¿Quieres modificar su daño base? ")){
            c[pos].dañoBase = leerEntero(sc, "Introduce el nuevo valor de daño del Campeón -> ");
        }
        if(tomaDecision(sc, "¿Quieres modificar su habilidad especial? ")){
            c[pos].habilidadEspecial = leerEntero(sc, "Introduce la nueva habilidad del Campeón -> ");
        }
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

    public static int eliminarCampeon (Scanner sc, Campeon [] c, int tope){

        //TODO: Explicar el método

        int pos = leerEnteroEnRango(sc, "Introduce la posición que ocupa el Campeón que quieres eliminar -> ", 0, tope - 1);
        if(tomaDecision(sc, "Se eliminará a " + c[pos].nombre + ", ¿quieres continuar? ")){
            c[pos].id = c[tope - 1].id;
            c[pos].nombre = c[tope - 1].nombre;
            c[pos].rol = c[tope - 1].rol;
            c[pos].nivel = c[tope - 1].nivel;
            c[pos].vida = c[tope - 1].vida;
            c[pos].dañoBase = c[tope - 1].dañoBase;
            c[pos].habilidadEspecial = c[tope - 1].habilidadEspecial;
            c[pos].objetos = c[tope - 1].objetos;
            c[pos].cantidadObjetos = c[tope - 1].cantidadObjetos;

            //Limpiamos los objetos del Campeón que hemos movido para que no se guarden si se genera otro Campeón
            c[tope - 1].cantidadObjetos = 0;
            c[tope - 1].objetos = null;

            tope--;
        }
        
        return tope;
    }

    public static void equiparObjeto (Scanner sc, Campeon [] c, int tope){
        int pos = leerEnteroEnRango(sc, "Introduce la posición del Campeón al que quieres dar un objeto -> ", 0, tope - 1);
        double probCalidad;
        int mod = 0;

        if(c[pos].cantidadObjetos < 3){
            c[pos].objetos[c[pos].cantidadObjetos] = new Objeto();
            System.out.print("Introduce el nombre del objeto -> ");
            c[pos].objetos[c[pos].cantidadObjetos].nombre = sc.nextLine();

            probCalidad = Math.random();

            if(probCalidad <= 0.15){
                c[pos].objetos[c[pos].cantidadObjetos].calidad = "Horrible";
                mod = -20;
            }
            else if (probCalidad > 0.15 && probCalidad <= 0.35){
                c[pos].objetos[c[pos].cantidadObjetos].calidad = "Malo";
                mod = -10;
            }
            else if (probCalidad > 0.35 && probCalidad <= 0.65){
                c[pos].objetos[c[pos].cantidadObjetos].calidad = "Normal";
                mod = 0;
            }
            else if (probCalidad > 0.65 && probCalidad <= 0.85){
                c[pos].objetos[c[pos].cantidadObjetos].calidad = "Bueno";
                mod = 10;
            }
            else if (probCalidad > 0.85 && probCalidad <= 1){
                c[pos].objetos[c[pos].cantidadObjetos].calidad = "Extraordinario";
                mod = 20;
            }
            
            c[pos].objetos[c[pos].cantidadObjetos].dañoBase = 50 + mod;
            System.out.println(c[pos].objetos[c[pos].cantidadObjetos].nombre + " tendrá un ataque de " + (50 + mod) + " puntos.");
            c[pos].cantidadObjetos += 1;

            if(c[pos].cantidadObjetos > 1){
                ordenarAlfabetico(c[pos].objetos, c[pos].cantidadObjetos);
            }
        }
        else{
            System.out.println("Este Campeón ha alcanzado el límite de objetos. Elimina uno primero antes de generar otro.");
        }
    }

    public static int eliminarObjeto (Scanner sc, Campeon [] c, int tope){
        int pos = leerEnteroEnRango(sc, "Introduce la posición que ocupa el Campeón con el objeto que quieres eliminar -> ", 0, tope - 1);
        int posObj = buscarObjeto(sc, "Introduce el nombre del objeto que quieres eliminar -> ", c, pos);
        if(tomaDecision(sc, "Se eliminará " + c[pos].objetos[posObj].nombre + ", ¿quieres continuar? ")){
            c[pos].objetos[posObj].nombre = c[pos].objetos[c[pos].cantidadObjetos - 1].nombre;
            c[pos].objetos[posObj].dañoBase = c[pos].objetos[c[pos].cantidadObjetos - 1].dañoBase;
            c[pos].objetos[posObj].calidad = c[pos].objetos[c[pos].cantidadObjetos - 1].calidad;

            c[pos].cantidadObjetos -= 1;

            if(c[pos].cantidadObjetos > 1){
                ordenarAlfabetico(c[pos].objetos, c[pos].cantidadObjetos);
            }
        }
        return c[pos].cantidadObjetos;
    }

    public static void mostrarEquipos (Campeon [] r, Campeon [] a, int topeRojo, int topeAzul){
        if (topeRojo == 0){
            System.out.println("Aún no hay campeones en el equipo rojo.");
            System.out.println("-----EQUIPO AZUL-----");
            for(int i = 0; i < topeAzul; i++){

                System.out.println("-----CAMPEÓN " + i + "-----");
                System.out.println("ID: " + c[i].id + ", Nombre: " + 
                    c[i].nombre + ", Rol: " + c[i].rol + ", Nivel: " +
                    c[i].nivel + ", Vida: " + c[i].vida + ", Daño base: " + 
                    c[i].dañoBase + ", Habilidad especial: " + c[i].habilidadEspecial);

                if(a[i].cantidadObjetos > 0){
                    for (int j = 0; j < a[i].cantidadObjetos; j++){

                        System.out.println("-----OBJETOS DE " + c[i].nombre + "-----");
                        System.out.println("Nombre: " + c[i].objetos[j].nombre +
                                        ", Calidad: " + c[i].objetos[j].calidad +
                                        ", Daño: " + c[i].objetos[j].dañoBase);
                    }
                }
            }  
        }
        else if (topeAzul == 0){
            System.out.println("Aún no hay campeones en el equipo azul");
            System.out.println("-----EQUIPO ROJO-----");
            for(int i = 0; i < topeAzul; i++){

                System.out.println("-----CAMPEÓN " + i + "-----");
                System.out.println("ID: " + c[i].id + ", Nombre: " + 
                    c[i].nombre + ", Rol: " + c[i].rol + ", Nivel: " +
                    c[i].nivel + ", Vida: " + c[i].vida + ", Daño base: " + 
                    c[i].dañoBase + ", Habilidad especial: " + c[i].habilidadEspecial);

                if(a[i].cantidadObjetos > 0){
                    for (int j = 0; j < a[i].cantidadObjetos; j++){

                        System.out.println("-----OBJETOS DE " + c[i].nombre + "-----");
                        System.out.println("Nombre: " + c[i].objetos[j].nombre +
                                        ", Calidad: " + c[i].objetos[j].calidad +
                                        ", Daño: " + c[i].objetos[j].dañoBase);
                    }
                }
            }
        }
        else{
            System.out.println("-----EQUIPO ROJO-----");
            for(int i = 0; i < topeRojo; i++){

                System.out.println("-----CAMPEÓN " + i + "-----");
                System.out.println("ID: " + c[i].id + ", Nombre: " + 
                    c[i].nombre + ", Rol: " + c[i].rol + ", Nivel: " +
                    c[i].nivel + ", Vida: " + c[i].vida + ", Daño base: " + 
                    c[i].dañoBase + ", Habilidad especial: " + c[i].habilidadEspecial);

                if(a[i].cantidadObjetos > 0){
                    for (int j = 0; j < a[i].cantidadObjetos; j++){

                        System.out.println("-----OBJETOS DE " + c[i].nombre + "-----");
                        System.out.println("Nombre: " + c[i].objetos[j].nombre +
                                        ", Calidad: " + c[i].objetos[j].calidad +
                                        ", Daño: " + c[i].objetos[j].dañoBase);
                    }
                }
            }
            System.out.println("-----EQUIPO AZUL-----");
            for(int i = 0; i < topeAzul; i++){
               
                System.out.println("-----CAMPEÓN " + i + "-----");
                System.out.println("ID: " + c[i].id + ", Nombre: " + 
                    c[i].nombre + ", Rol: " + c[i].rol + ", Nivel: " +
                    c[i].nivel + ", Vida: " + c[i].vida + ", Daño base: " + 
                    c[i].dañoBase + ", Habilidad especial: " + c[i].habilidadEspecial);

                if(a[i].cantidadObjetos > 0){
                    for (int j = 0; j < a[i].cantidadObjetos; j++){

                        System.out.println("-----OBJETOS DE " + c[i].nombre + "-----");
                        System.out.println("Nombre: " + c[i].objetos[j].nombre +
                                        ", Calidad: " + c[i].objetos[j].calidad +
                                        ", Daño: " + c[i].objetos[j].dañoBase);
                    }
                }
            }
        }
    }

    public static int cargarEquipo (Campeon [] c, String archivoBinario){

        //TODO: explicar el método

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

        //TODO: explicar el método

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
       System.out.println("\n---MENÚ DE INVOCACIÓN---");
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
        int topeEquipoRojo = 0, topeEquipoAzul = 0; 
        // LEER ---> Los topes habrá que determinarlos según los metodos de creación del campeón y de los de carga de archivos. Se irán editando al eliminar y hacer cosas en general.
        
        

        Scanner sc = new Scanner (System.in);

        for (int i = 0; i < equipoRojo.length; i++){
            equipoRojo[i] = new Campeon();
            
        } 

        for(int i = 0; i < equipoAzul.length; i++){
            equipoAzul[i] = new Campeon();
            
        }

        System.out.println("Videojuego TeamfightTactics del GRUPO P, formado por "+
                            "Pablo Ascanio Carballo, " + 
                            "Paloma García Navas, " +
                            "Pablo Riquelme Vegas " +
                            "y Samuel Sanz Villar");
        System.out.println("----------------------------------------------------------------");

        do{
            
            mostrarMenu();
            opcion = leerEnteroEnRango(sc, "¿Qué quieres hacer ahora? -> ", 1, 15);
            sc.nextLine(); //Limpiar el escáner
            switch (opcion) {
                case 1:
                    //Creación del campeón

                    if (filtrarEquipo(sc, equipoRojo, equipoAzul, topeEquipoAzul, topeEquipoRojo) == equipoRojo){
                        if(topeEquipoRojo == MAX_CAMPEONES){
                            System.out.println("El equipo rojo está completo. Elimina un campeón antes de generar otro y vuelve a intentarlo.");
                        }
                        else{
                            topeEquipoRojo = generarCampeon(sc, equipoRojo, topeEquipoRojo);
                        }
                    }
                    else{
                        if(topeEquipoAzul == MAX_CAMPEONES){
                            System.out.println("El equipo azul está lleno. Elimina un campeón antes de generar otro y vuelve a intentarlo.");
                        }
                        else{
                            topeEquipoAzul = generarCampeon(sc, equipoAzul, topeEquipoAzul);
                        }
                    }                    
                    
                    break;

                case 2:
                    //Sube 1 nivel el campeón seleccionado

                    if (filtrarEquipo(sc, equipoRojo, equipoAzul, topeEquipoAzul, topeEquipoRojo) == equipoRojo){
                        if(topeEquipoRojo == 0){
                            System.out.println("El equipo rojo está vacío. Genera un campeón primero y vuelve a intentarlo.");
                        }
                        else{
                            subirNivel(sc, equipoRojo, topeEquipoRojo);
                        }
                    }
                    else{
                        if(topeEquipoAzul == 0){
                            System.out.println("El equipo azul está vacío. Genera un campeón primero y vuelve a intentarlo.");
                        }
                        else{
                            subirNivel(sc, equipoAzul, topeEquipoAzul);
                        }
                    }
                                        
                    break;

                case 3:
                    //Indicar equipos y pos. y modificar atributos de campeón

                    if (filtrarEquipo(sc, equipoRojo, equipoAzul, topeEquipoAzul, topeEquipoRojo) == equipoRojo){
                        if(topeEquipoRojo == 0){
                            System.out.println("El equipo rojo está vacío. Genera un campeón primero y vuelve a intentarlo.");
                        }
                        else{
                            modificarCampeon(sc, equipoRojo, topeEquipoRojo);
                        }
                    }
                    else{
                        if(topeEquipoAzul == 0){
                            System.out.println("El equipo azul está vacío. Genera un campeón primero y vuelve a intentarlo.");
                        }
                        else{
                            modificarCampeon(sc, equipoAzul, topeEquipoAzul);
                        }
                    }

                    break;

                case 4:
                    //Seleccionar un equipo e introducir nombre, muestra pos. y atributos
                    
                    if (filtrarEquipo(sc, equipoRojo, equipoAzul, topeEquipoAzul, topeEquipoRojo) == equipoRojo){
                        if(topeEquipoRojo == 0){
                            System.out.println("El equipo rojo está vacío. Genera un campeón primero y vuelve a intentarlo.");
                        }
                        else{
                            buscarCampeon(sc, equipoRojo, topeEquipoRojo);
                        }
                    }
                    else{
                        if(topeEquipoAzul == 0){
                            System.out.println("El equipo azul está vacío. Genera un campeón primero y vuelve a intentarlo.");
                        }
                        else{
                            buscarCampeon(sc, equipoAzul, topeEquipoAzul);
                        }
                    }

                    break;

                case 5:
                    //Indicar equipo y pos. y eliminar dicho campeón. Eliminar también los objetos que tenga para que no pasen al siguiente que ocupe esa pos.
                    
                    if (filtrarEquipo(sc, equipoRojo, equipoAzul, topeEquipoAzul, topeEquipoRojo) == equipoRojo){
                        if(topeEquipoRojo == 0){
                            System.out.println("El equipo rojo está vacío. Genera un campeón primero y vuelve a intentarlo.");
                        }
                        else{
                            topeEquipoRojo = eliminarCampeon(sc, equipoRojo, topeEquipoRojo);
                        }
                    }
                    else{
                        if(topeEquipoAzul == 0){
                            System.out.println("El equipo azul está vacío. Genera un campeón primero y vuelve a intentarlo.");
                        }
                        else{
                            topeEquipoAzul = eliminarCampeon(sc, equipoAzul, topeEquipoAzul);
                        }
                    }
                    
                    break;

                case 6:
                    //Indicar equipo y pos., dar SOLO nombre de objeto, atributos aleatorios (orden alfabético)
                    
                    if (filtrarEquipo(sc, equipoRojo, equipoAzul, topeEquipoAzul, topeEquipoRojo) == equipoRojo){
                        if(topeEquipoRojo == 0){
                            System.out.println("El equipo rojo está vacío. Genera un campeón primero y vuelve a intentarlo.");
                        }
                        else{
                            equiparObjeto(sc, equipoRojo, topeEquipoRojo);
                        }
                    }
                    else{
                        if(topeEquipoAzul == 0){
                            System.out.println("El equipo azul está vacío. Genera un campeón primero y vuelve a intentarlo.");
                        }
                        else{
                            equiparObjeto(sc, equipoAzul, topeEquipoAzul);
                        }
                    }

                    break;
                
                case 7:
                    //Indicar equipo, id. y nombre de objeto a eliminar. Volver a ordenar tras eliminar

                    if (filtrarEquipo(sc, equipoRojo, equipoAzul, topeEquipoAzul, topeEquipoRojo) == equipoRojo){
                        if(topeEquipoRojo == 0){
                            System.out.println("El equipo rojo está vacío. Genera un campeón primero y vuelve a intentarlo.");
                        }
                        else{
                            eliminarObjeto(sc, equipoRojo, topeEquipoRojo);
                        }
                    }
                    else{
                        if(topeEquipoAzul == 0){
                            System.out.println("El equipo azul está vacío. Genera un campeón primero y vuelve a intentarlo.");
                        }
                        else{
                            eliminarObjeto(sc, equipoAzul, topeEquipoAzul);
                        }
                    }

                    break;

                case 8:
                    //Muestra ambos equipos con campeones (todo) + objetos (todo)
                    if(topeEquipoAzul == 0 && topeEquipoRojo == 0){
                        System.out.println("Aún no hay campeones registrados en ningún equipo." +
                                            "Genera alguno primero y vuelve a intentarlo");                        
                    }
                    else{
                        mostrarEquipos(equipoRojo, equipoAzul, topeEquipoRojo, topeEquipoAzul);
                    }
                    break;

                case 9:
                    //Simulación de batalla por turnos
                    if(topeEquipoAzul == 0 || topeEquipoRojo == 0){
                        System.out.println("Al menos uno de los equipos no tiene campeones. " +
                                            "Asegúrate de que ambos equipos se encuentren en condiciones de pelear " +
                                            "antes de comenzar la batalla.");
                    }
                    else{
                        //TODO: simularBatalla(equipoRojo, equipoAzul, topeEquipoRojo, topeEquipoAzul);
                    }
                    break;

                case 10:
                    //Elimina todos los campeones y objetos de los 2 equipos

                    //TODO: eliminarTodo(equipoRojo, equipoAzul, topeEquipoRojo, topeEquipoAzul);
                    topeEquipoRojo = 0;
                    topeEquipoAzul = 0;

                    break;

                case 11:
                    //Almacenar cada equipo en su respectivo archivo binario desde el array

                        //LEER ----> Esto lo separo por filtrar pero entiendo que lo mismo con separar si están los dos vacíos vale, vamos viendo
                        
                    if(topeEquipoAzul == 0 && topeEquipoRojo == 0){
                        System.out.println("Aún no hay campeones registrados en ningún equipo. " +
                                            "Genera alguno primero y vuelve a intentarlo");                        
                    }
                    else if (topeEquipoRojo == 0){
                        System.out.println("Aún no hay campeones en el equipo rojo.");
                        //TODO: guardarEquipo (equipoAzul, topeEquipoAzul, "equipo_azul.dat");
                    }
                    else if (topeEquipoAzul == 0){
                        System.out.println("Aún no hay campeones en el equipo azul");
                        //TODO: guardarEquipo (equipoRojo, topeEquipoRojo, "equipo_rojo.dat");
                    }
                    else{
                        //De momento pongo dos métodos separados pero creo que se puede hacer en uno solo, ya veremos
                            //TODO: guardarEquipo (equipoRojo, topeEquipoRojo, "equipo_rojo.dat");
                            //TODO: guardarEquipo (equipoAzul, topeEquipoAzul, "equipo_azul.dat");
                    }
                    break;                    

                case 12:
                    //Cargar cada equipo en el array desde su respectivo archivo binario + valores a los topes

                    topeEquipoRojo = cargarEquipo(equipoRojo, "equipo_rojo.dat");
                    topeEquipoAzul = cargarEquipo(equipoAzul, "equipo_azul.dat");
                    
                    break;

                case 13:
                    //Guardar SOLO nombres de todos los campeones generados

                    if(topeEquipoAzul == 0 && topeEquipoRojo == 0){
                        System.out.println("Aún no hay campeones registrados en ningún equipo. " +
                                            "Genera alguno primero y vuelve a intentarlo");
                    }
                    else{
                        guardarNombreTXT(equipoAzul, equipoRojo, topeEquipoAzul, topeEquipoRojo, "nombre_campeones.txt");
                    }   
                    break;

                case 14:
                    //Muestra SOLO los nombres almacenados de campeones

                    //TODO: mostrarNombresTXT();

                    break;

                case 15:
                    //salir de la partida
                    System.out.println("¡Hasta la próxima!");
                
                default:
                    System.out.println("Introduce una opción válida entre 1 y 15");
                    break;
            }

        } while (opcion != 15);
        sc.close();

    }

}
