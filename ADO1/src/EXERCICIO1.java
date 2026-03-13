import java.util.Scanner;

public class EXERCICIO1 {

    public static void main(String[]args){

        Scanner leia = new Scanner(System.in);

        float D, V, VD;

        System.out.println("Insira o valor da compra do cliente: ");
        V = leia.nextFloat();

        if (V >= 300){
            D = (float) (V * 0.2);
            VD = V - D;
            System.out.printf("\nO desconto da compra do cliente é: R$ %.2f", D);
            System.out.printf("\nO valor com desconto de aplicado é: R$ %.2f", VD);
        } else if (V < 300 && V > 0){
            D = (float) (V * 0.15);
            VD = V - D;
            System.out.printf("\nO desconto da compra do cliente é: R$ %.2f", D);
            System.out.printf("\nO valor com desconto de aplicado é: R$ %.2f", VD);
        }


    }

}
