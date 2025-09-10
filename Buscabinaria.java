import java.util.Arrays;
public class atividade {

    public static int buscar(int[] array, int valorProcurado){
       Arrays.sort(array);

        System.out.println("\nArray ordenado"+ Arrays.toString(array));
        int inicio =0;
        int fim = array.length -1;

        while (inicio <= fim){
            int meio = inicio + (fim - inicio) / 2;

            if(array[meio]==valorProcurado){
                System.out.println("\n Busca Binária!!! \n Valor: " + valorProcurado + "\n Valor encontrado no índice: " + meio);
                return meio;
            }
            if(array[meio] > valorProcurado){
                fim = meio - 1;
            } else{
                inicio = meio +1;
            }
        }
        System.out.println("\n Busca  Binária!!! \n Valor:" + valorProcurado + "Índice não encontrado....");
        return -1;

    }

    public static void main(String[] args) {
        int[] num = {1, 5, 8, 8, 8, 12, 15};
        int num_procurado = 8 ;
        int num_inexistente= 2;

        buscar(num, num_procurado); 
        buscar(num, num_inexistente);



    }
    
}
