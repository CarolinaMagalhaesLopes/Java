import java.util.*;

public class aulasferias{
    public static void main(String[]args){
        Scanner ler = new Scanner(System.in);

        System.out.println("\n Quantos alunos tem na turma:");
        int qts_alunos= ler.nextInt();

        System.out.println("Quantas notas cada aluno vão receber:");
        int qts_notas= ler.nextInt();


        String [] nomes = new String [qts_alunos];
        double [][] notas = new double [qts_alunos][qts_notas];

        //cadastrar alunos e notas
        for(int i=0; i<qts_alunos; i++){
            ler.nextLine();

            System.out.printf("\nNome do Aluno %d:", i+1);
            nomes[i]= ler.nextLine();

            for(int j=0; j<qts_notas; j++){
            System.out.printf("Nota %d do aluno %s:", j+1, nomes[i]);
            notas [i][j]= ler.nextDouble();

            }
        }

        //Calcular e exibir as médias
        System.out.println("\n Relatório de notas:");
        System.out.println("\n____________________________________________________");
        System.out.printf("%-20s %-10s %s\n", "Aluno", "Média", "Situação");
        System.out.println("\n_____________________________________________________");

        for(int i=0; i<qts_alunos; i++){
            double soma = 0;
            for(int j=0; j<qts_notas; j++){
                soma += notas[i][j];

            }
            double media= soma / qts_notas;
            String situacao= (media>=7) ? "Aprovado": (media >=5) ? "Exame" : "Reprovado";
            System.out.printf("%-20s %-10.2f %s\n", nomes[i], media,situacao);
        }
        ler.close();
    }
}