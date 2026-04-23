public class MetodoSeleccion {
    public static void sort(int[]arr) {
        int tam=arr.length;
        for(int i=0;i<tam-1;i++){
            int indiceDelMenor=i;
            for(int j=0;j<arr.length;j++){
                if(arr[indiceDelMenor]>arr[j]){
                    indiceDelMenor=j;//actualizo el indice
                }


            }
            if(i !=indiceDelMenor){//Intercambio
                int aux=arr[i];
                arr[i]=arr[indiceDelMenor];
                arr[indiceDelMenor]=aux;
            }
        }
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int indiceDelMayor=i;
            for(int j=0;j<arr.length;j++){
                if(arr[indiceDelMayor]>arr[j]){
                    indiceDelMayor=j;//actualizo el indice
                }


            }
            if(i !=indiceDelMayor){//Intercambio
                int aux=arr[i];
                arr[i]=arr[indiceDelMayor];
                arr[indiceDelMayor]=aux;
            }
        }

    }
    public void printArray(int[] arr) {
        for(int n : arr){
            System.out.print(n+ ", ");
        }
        System.out.println("");
    }
}