import java.util.Scanner;
public class Q10 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Diga sua idade:");
          int idade=input.nextInt();
        int dias=idade*365;
        int meses=idade*12;
        System.out.println("Idade: "+idade+" anos.");
        System.out.println("Equivale a "+meses+" meses e "+dias+" dias.");
    }
}
