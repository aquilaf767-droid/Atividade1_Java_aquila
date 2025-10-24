import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Digite nota 1:");
          double n1=input.nextDouble();
        System.out.println("Digite a nota 2:");
          double n2=input.nextDouble();
        System.out.println("Digite a nota 3:");
          double n3=input.nextDouble();
        double media=(n1+n2+n3)/3;
        System.out.println("Média: "+media);
        if(media>=7){
            System.out.println("Aprovado!");
        }else{
            System.out.println("Reprovado!");
        }
    }
}
