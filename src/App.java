public class App {
    public static void main(String[] args) throws Exception {
        int[]numeros={10,0,-5,5,25,2};
        //runBubbleSort();
        runBubbleSortAvz();
        MetodoSeleccion();

    }

        // public static void runBubbleSort(){
        //         System.out.println("Metodo Burbuja");
        //         int []numeros ={-5,10,2,0,7};
        //         // Intancia de la clase
        //         BubbleSort bubbleSort = new BubbleSort();
        //         bubbleSort.printArreglo(numeros);
        //         //Ascendente
        //         bubbleSort.sortAscendente(numeros);
        //         bubbleSort.printArreglo(numeros);
        //         //Descendente
        //         bubbleSort.sortDescendente(numeros);
        //         bubbleSort.printArreglo(numeros);
        //         //Void sort
        //         bubbleSort.sort(numeros, true);
        //         bubbleSort.printArreglo(numeros);
        //         bubbleSort.sort(numeros, false);
        //         bubbleSort.printArreglo(numeros);
        // }

    public static void runBubbleSortAvz(){

        int[] array = new int[] {9,2,3,0,8,5,10,50,100};
        //Instanciar clase
        BubbleSortAvz bSortAvz = new BubbleSortAvz(array);
        bSortAvz.printArray(array);
        // bSortAvz.sort(false);
        // bSortAvz.printArray(array);
        bSortAvz.sort(true);
        bSortAvz.printArray(array);
    }
    public static void MetodoSeleccion(){
        //instanciar la clase seleccion
        MetodoSeleccion mSeleccion= new MetodoSeleccion();
        int []arr =new int[] {1,10,7,9,0,1,3,4};
        mSeleccion.printArray(arr);
        mSeleccion.sort(arr);
        mSeleccion.printArray(arr);
        mSeleccion.sortDes(intarr);
        mSeleccion.printArray(arr);

    }
}