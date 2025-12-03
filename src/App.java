public class App {
    public static void rotacionDefercha (int[] array, int numero, int posicion){
        for (int i = array.length-1; i > posicion; i--){
            array[i] = array[i-1];
        }
        array[posicion] = numero;
    }
    public static void pintaTopTabla() {
        System.out.printf("""
                 ___________________________________________________________________________________________________________
                |           |       |       |       |       |       |       |       |       |       |       |       |       |
                |   Índice  |   0   |   1   |   2   |   3   |   4   |   5   |   6   |   7   |   8   |   9   |   10  |   11  |
                |___________|_______|_______|_______|_______|_______|_______|_______|_______|_______|_______|_______|_______|
                |           |       |       |       |       |       |       |       |       |       |       |       |       |
                |   Valor   |""");
    }

    public static void pintarBottomTabla() {
        System.out.printf("""

                |___________|_______|_______|_______|_______|_______|_______|_______|_______|_______|_______|_______|_______|
                """);
    }

    public static void pintaTablaFUll(int[] array) {
        pintaTopTabla();
        for (int i = 0; i < array.length; i++) {
            System.out.printf("""
                    %5s  |""", array[i]);
        }
        pintarBottomTabla();
    }

    public static void main(String[] args) throws Exception {
        int[] array;
        array = new int[12];
        for (int i = 0; i < array.length; i++) {
            array[i] = (int) (Math.random() * 201);
        }
        System.out.println("Array original:");
        pintaTablaFUll(array);
        System.out.println();
        System.out.println();
        boolean correcto = false;
        int numero = 0;
        int posicion = 0;
        while (!correcto) {
            numero = Integer.parseInt(System.console().readLine("Introduzca el número que quiere insertar: "));
            posicion = Integer.parseInt(System.console().readLine("Introduzca la posición en la que lo quiere insertar: "));
            if (posicion < 0 || posicion > 11)
                System.out.println("Inserta una posicion válida tonto, que las tienes arriba (Índice)...");
            else 
                correcto = true;
        }
        rotacionDefercha(array, numero, posicion);
        pintaTablaFUll(array);
    }
}
