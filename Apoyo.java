import java.util.List;
import java.util.Optional;
import java.util.Scanner;

class Estudiante{
    private String nombre;
    private String curso;
    private double nota;

    public Estudiante(String nombre, String curso, double nota){
        this.nombre = nombre;
        this.curso = curso;
        this.nota = nota;
    }

    public String getNombre(){
        return nombre;
    }

    public String getCurso(){
        return curso;
    }

    public Double getNota(){
        return nota;
    }
}

public class Apoyo{
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Estudiante> estudiantes = List.of(
        new Estudiante("BENJAMIN AGUIRRE", "BASE DE DATOS", 1.0),
            new Estudiante("LUIS BAHAMONDE", "PARADIGMAS DE PROGRAMACION", 2.5),
            new Estudiante("MAIRA BRANTE", "BASE DE DATOS", 3.0),
            new Estudiante("LEONARDO BURGOS", "PARADIGMAS DE PROGRAMACION", 3.5),
            new Estudiante("PATRICIO CABRERA", "BASE DE DATOS", 4.0),
            new Estudiante("JUAN CALDERON", "PARADIGMAS DE PROGRAMACION", 7.0),
            new Estudiante("AGUSTIN CARMONA", "PARADIGMAS DE PROGRAMACION", 4.5),
            new Estudiante("JORGE CASTILLO", "BASE DE DATOS", 5.0),
            new Estudiante("MATIAS CATALAN", "PARADIGMAS DE PROGRAMACION", 5.5),
            new Estudiante("MARTIN CERPA", "BASE DE DATOS", 6.0),
            new Estudiante("MARCOS CONTRERAS", "PARADIGMAS DE PROGRAMACION", 6.5),
            new Estudiante("TOMÁS CONTRERAS", "BASE DE DATOS", 2.0),
            new Estudiante("SEBASTIAN EICHLER", "PARADIGMAS DE PROGRAMACION", 2.5),
            new Estudiante("BENJAMIN FARIAS", "BASE DE DATOS", 3.0),
            new Estudiante("JAVIER GOMEZ", "PARADIGMAS DE PROGRAMACION", 3.5),
            new Estudiante("JORGE GRILLET", "BASE DE DATOS", 4.0),
            new Estudiante("FRANK HAFELIN", "PARADIGMAS DE PROGRAMACION", 4.5),
            new Estudiante("SEBASTIÁN HIDALGO", "BASE DE DATOS", 5.0),
            new Estudiante("GABRIEL HIDALGO", "PARADIGMAS DE PROGRAMACION", 5.5),
            new Estudiante("ZAID ISAMIT", "BASE DE DATOS", 2.8),
            new Estudiante("VANESSA LAGOS", "PARADIGMAS DE PROGRAMACION", 6.5),
            new Estudiante("MANUEL MACCHIAVELLO", "BASE DE DATOS", 1.0),
            new Estudiante("CRISTÓBAL MAGNATA", "PARADIGMAS DE PROGRAMACION", 2.5),
            new Estudiante("IVAN MANDIOLA", "BASE DE DATOS", 2.6),
            new Estudiante("OMAR MILLAR", "PARADIGMAS DE PROGRAMACION", 3.5),
            new Estudiante("JOAQUÍN NAVARRO", "BASE DE DATOS", 4.0),
            new Estudiante("CLAUDIO OJEDA", "PARADIGMAS DE PROGRAMACION", 4.5),
            new Estudiante("ANDRÉS OLGUÍN", "BASE DE DATOS", 5.0),
            new Estudiante("MAXIMILIANO PARRA", "PARADIGMAS DE PROGRAMACION", 5.5),
            new Estudiante("HECTOR PEÑA", "BASE DE DATOS", 6.0),
            new Estudiante("IGNACIO PINO", "PARADIGMAS DE PROGRAMACION", 6.5),
            new Estudiante("DHYLAN PIZARRO", "BASE DE DATOS", 5.5),
            new Estudiante("CAMILO QUINTANA", "PARADIGMAS DE PROGRAMACION", 2.5),
            new Estudiante("JHON ROJAS", "BASE DE DATOS", 3.0),
            new Estudiante("JUAN SOTO", "PARADIGMAS DE PROGRAMACION", 3.5),
            new Estudiante("ANAÍS TUTELEERS", "BASE DE DATOS", 4.0),
            new Estudiante("MAXIMILIANO VALDES", "PARADIGMAS DE PROGRAMACION", 4.5),
            new Estudiante("BENJAMIN VILLARROEL", "BASE DE DATOS", 5.0),
            new Estudiante("GONZALO YUSEFF", "PARADIGMAS DE PROGRAMACION", 5.5)
    );

    public static boolean FlagCurso(String nombre, String curso){
        return estudiantes.stream().filter(e -> e.getNombre().equals(nombre)).anyMatch(e-> e.getCurso().equals(curso));
    }

    public static boolean StatusAprobado (String nombre){
        return estudiantes.stream().filter(e -> e.getNombre().equals(nombre)).anyMatch(e -> e.getNota() >= 4.0);
    }

    public static Optional<Estudiante> buscarEstudiante(String nombre){
        return estudiantes.stream().filter(e -> e.getNombre().equals(nombre)).findFirst();        
    }

    public static void consultarStatus(){
        System.out.print("ingrese nombre del alumno: ");
        String nombre = scanner.nextLine();
        System.out.print("ingrese curso: ");
        String curso = scanner.nextLine();
        if (FlagCurso(nombre, curso)){
            System.out.println(nombre + " pertenece al curso " + curso);
        }
        else{
            System.out.println(nombre+ " no pertenece al curso " + curso);
        }
    }
    
    public static void StatusEstudiante(){
        System.out.print("Ingrese nombre del estudiante: ");
        String nombre = scanner.nextLine();
        Optional<Estudiante> encontrado = buscarEstudiante(nombre);
        if (encontrado.isPresent()){
            Estudiante estudiante = encontrado.get();
            String estado = estudiante.getNota() >= 4.0 ?  "Aprobado" : "Reprobado";
            
            System.out.println("Nombre: " + estudiante.getNombre());
            System.out.println("Curso: " + estudiante.getNurso());
            System.out.println("Nombre: " + estudiante.getNota());
            System.out.println("Nombre: " + estado);
        }
        else{
            System.out.println("Estudiante no encontrado.");
        }
    }

    public static void calculadora(){
        System.out.print("ingrese primer numero:");
        double numero1 = scanner.nextDouble();
        System.out.print("ingrese operacion (+, -, *, /):");
        String operacion = scanner.next();
        System.out.print("ingrese segundo numero: ");
        double numero2 = scanner.nextDouble();
        scanner.nextLine();

        if (operacion.equals("+")){
            System.out.println("Resultado: " + (numero1 + numero2));
        }
        else if (operacion.equals("-")){
            System.out.println("Resultado: " + (numero1 - numero2));
        }
        else if (operacion.equals("*")){
            System.out.println("Resultado: " + (numero1 * numero2));
        }
        else if (operacion.equals("/")){
            if(numero2== 0){
                System.out.println("No se puede dividir por cero");
            }
            else{
                System.out.println("Resultado: " + (numero1 / numero2));
            }
            }
        }
    public static void menu(){
    int opcion;
    do{
        System.out.println();
        System.out.println("------------- Apoyo Academico ------------");
        System.out.println("1. Consultar si esta inscrito en curso");
        System.out.println("2. Mostrar estado de estudiante");
        System.out.println("3. Calculadora");
        System.out.println("4. Salir");
        System.out.println("Seleccione una opcion: ");

        opcion = scanner.nextInt();
        scanner.nextLine();

        if (opcion == 1){
            consultarStatus();
        }
        else if (opcion == 2){
            StatusEstudiante();
        }
        else if (opcion == 3){
            calculadora();
        }
        else if (opcion == 4){
            System.out.println("Progama finalizado");
        }
        else {
            System.out.println("Opcion no valida.");
        }    
    }
    while (opcion != 4);
    } 

    public static void main(String[] args){
    menu();
    }
}