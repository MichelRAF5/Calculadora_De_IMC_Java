import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        Calculadora cal= new Calculadora();

        char sair;

        do {
            System.out.println("===========================");
            System.out.println("Vamos calcular seu IMC!");

            System.out.println("Digite sua altura (em metros)");
            double altura= sc.nextDouble();
            System.out.println("Digite seu peso (em Kg)");
            double peso= sc.nextDouble();

            System.out.println(cal.Classificacao(cal.IMC(altura, peso)));

            System.out.println("Deseja sair? (s/n)");
            sair= sc.next().charAt(0);

            // Contando 1 segundos para a exibição da mensagem, para assim fechar
            if (Character.toLowerCase(sair) == 's') {
                System.out.println("Fechando o programa...");
                try {
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e){
                    System.out.println();
                }
            }

        } while (Character.toLowerCase(sair) != 's');
        sc.close();
    }
}
