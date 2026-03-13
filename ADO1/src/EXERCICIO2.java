import java.util.Scanner;

    public class EXERCICIO2 {

         public static void main(String[]args){

        Scanner leia = new Scanner(System.in);
        int ano;

        System.out.println("Insira um ano de quatro dígitos:");
        ano = leia.nextInt();

        
        if (ano % 4 == 0){
            System.out.printf("O ano " + ano + " é BISSEXTO!");
        } else if (ano % 4 != 0) {
            System.out.printf("O ano " + ano +" NÃO é BISSEXTO!");
        }
    }
}
    