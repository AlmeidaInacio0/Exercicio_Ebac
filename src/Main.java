import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        exercicio8();
    }
    public static void exercicio8(){
        //pegar 1 nome

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um nome");
        String nome = scanner.nextLine();

        //pegar um numero +

        System.out.println("Digite um numero positivo");
        int num = scanner.nextInt();
        //exibir o numero de forma crescente e decresente

        System.out.println("\n numero crescente");
        for (int i = 0; i <= num; i++) {
            System.out.println(i + "");
        }
        System.out.println("\n numero decresente");
        for (int i =num; i >= 0; i--) {
            System.out.println(i + "");
        }
        // if nome tiver mais de 6 letras, exibir a quantidade de letras if else exibir so uma
        int conte = 0;
        if (nome.length() > 6){
            while (conte < num){
                System.out.println(nome);
                conte++;
            }
        } else {
            System.out.println(nome);
        }
    }
}