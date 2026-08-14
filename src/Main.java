import java.io.FileNotFoundException;
import java.io.FileReader;

public class Main {
    public static void main(String[] args) {
        // Exceptions - Example 1
        try {
            FileReader archivo = new FileReader("datos.txt");
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Hola");

        // Exceptions - Example 2
        int a = 2;
        int b = 0;
//        try {
//            int resultado = a / b;
//        } catch (ArithmeticException e) {
//            System.out.println(e.getMessage());
//        }
        if (b == 0){
            System.out.println("La division entre 0 no es posible");
        }
        else{
            System.out.println(a/b);
        }
        System.out.println("Hola 2");

        // Exceptions - Example 3
        String texto = null;
        if (texto != null)
        {
            System.out.println(texto.length());
        }
        System.out.println("Hola 3");

        // Exceptions - Example 4
        int [] numeros = {10, 20, 30};
        int index = 3;
        System.out.println(numeros.length);
        if (index > numeros.length - 1){
            System.out.println("Indice fuera del rango de la lista");
        }
        else {
            System.out.println(numeros[index]);
        }
        System.out.println("Hola 4");
    }
}