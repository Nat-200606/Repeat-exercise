import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] no = new int[14]; // numero dos operarios
        String genero;
        int m=0; //Male
        int f=0; //Female
        int averageM = 0; // media de pecas homens
        int averageF = 0; // media de pecas mulheres
        int np; // numero de pecas
        int npt = 0; //numero de pecas total
        int sm = 1700; // Salario minimo
        double fp = 0; // Folha de pagamento
        int best =0;//melhor np
        int bestF;//funcionario com o melhor np
        double salario;
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < 5; i++){
            System.out.println("Insira o numero do "+ (i+1) + " operario:");
            no[i] = input.nextInt();
            System.out.println("Insira o numero de pecas fabricada pelo operario de numero "+no[i]);
            np = input.nextInt();
            npt+= np;
           if(np <= 30){
               System.out.println("O operario de numero "+ no[i] +" recebera "+sm);
               fp+= sm;
           }else  if(np > 30 && np < 50){
               salario = sm + ((np-30)*0.03*sm);
               System.out.println("O operario de numero "+ no[i] +" recebera "+salario);
               fp+= salario;
           } else if (np >= 50) {
               salario = sm + ((np-30)*0.05*sm);
               fp+= salario;
               System.out.println("O operario de numero "+ no[i] +" recebera "+salario);
           }
            System.out.println("Insira o genero do operario de numero "+no[i]+" [m/f]");
           genero = input.next();
           if(genero.equals("m")){
               averageM += np;
               m++;
           }else if(genero.equals("f")){
               averageF += np;
               f++;
           }
           if (np > best) {
               bestF = no[i];
               best = np;
           }
        }
        averageM = (int) (averageM/(m+0.0000001));
        averageF = (int) (averageF/(f+0.000001));
        System.out.println("Media de pecas mulheres: "+averageF);
        System.out.println("Media de pecas homens: "+averageM);
        System.out.println("O total da folha de pagamentos e de "+fp);
        System.out.println("O melhor funcionario foi o de numero "+best);
        System.out.println("O numero de pecas produzidas pela fabrica foi de "+npt);
    }
}