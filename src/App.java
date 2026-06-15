public class App {
    public static void main(String[] args) throws Exception {

        //runEjericio1();
        System.out.println("Ejercicio 1: ");
        System.out.println( "suma consecutiva del 5");
            int res = runEjercicio1(5);
        System.out.println(" Es: "+ res);
        

        //runEjercicio2();
        System.out.println("Ejercicio 2 : ");
        long res2 = runEjercicio2(2,3);
        System.out.println(" Respuesta: " + res2);

    }
    
    //Ejericio 1
    //Escribe una función recursiva que calcule la suma de 
    //todos los números enteros consecutivos desde 1 hast 
    //a un número dado n. Por ejemplo, si n es igual a 5,
    //la función debe devolver 1 + 2 + 3 + 4 + 5 = 15

    
    private static int runEjercicio1(int n) { //n=5
        //Caso Base: n = 1;
         if( n == 1){
            return 1;
         }
         // Caso recursivo
         int res = n + runEjercicio1(n-1);
         return res;
    }




    //Ejericio 2 
    // Potencia de un número: Escribe una funcion recurisva que calcule
    // la potencia de un numero base elevado a un exponente entero exponente.
    // Por ejemplo, si base es 2 y exponente es 3, la funcion debe devolver 2^3 = 8.
    
    private static int runEjercicio2( int base , int exponente) {
        //caso base
        if( exponente == 1){
            return base;

        }
        // caso recursivo
        return base * runEjercicio2(base, exponente -1);
      
    }


    }


