
public class Main {
    
    public static void main(String [] args){
        String nombre;
        int a, b, c;
        
        nombre = "Cesar Esteban";
        int edad = 25;
        a = 1;
        b = 2;
        c = 3;
        
        System.out.println(nombre);
        System.out.println(edad);
        System.out.println(a + b + c );
        
        //nueva forma de definir las variables
        var primerNombre = "Cesar ";
        var segundoNombre = "Esteban";
        var misNombres = primerNombre + segundoNombre;
        System.out.println("Mi nombre: " + misNombres);
    }
}
 