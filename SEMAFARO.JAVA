import java.util.Scanner;

public class semafaro {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a cor do semáforo!");
        String cor = scanner.nextLine();

        String corMaiusculas = cor.toUpperCase();

        if (corMaiusculas.equals("VERDE")) {
            System.out.println("Siga em frente!");
        } else if (corMaiusculas.equals("AMARELO")) {
            System.out.println("Atenção! Prepare-se para parar.");
        } else if (corMaiusculas.equals("VERMELHO")) {
            System.out.println("Pare!");
        } else {
            System.out.println("Cor inválida. Use verde, amarelo ou vermelho.");
        }

        scanner.close();
    }
}