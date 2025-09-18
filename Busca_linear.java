public class linear{
    public static  int buscar(int[]array, int valorProcurado){
        //Itera sobre cada elemento do array, começando do índice 0
        for(int i=0; i< array.length;i++){
            //Compara o elemento atual (array[i]) com o valor que estamos procurando
            if(array[i]== valorProcurado){
                // se encontrar o valor retorna índice (posição) onde ele está.
                System.out.println("\n Busca Linear: Valor: " + valorProcurado+" encontrado no índice"+ i);
                return i;
            }
        }

        //se o loop terminar e o valor não for encontrado, retorna -1 para indicar que o valor não existe no array
        System.out.println("\n Busca Linear. Valor: "+ valorProcurado+" Não encontrado");
        return -1;

    }
    public static void main(String[] args) {

     int[] idsClientes={105, 201,350, 422, 599,608};
     int idProcurado= 422;
     int idInexistente= 999;   

     buscar(idsClientes, idProcurado); //exemplo de busca bem sucedida
     buscar(idsClientes, idInexistente);//Exemplo de busca sem sucesso
    }
}