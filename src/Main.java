import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numeroSecreto = new Random().nextInt(100) + 1;
        int numeroUsuario = 0;
        int tentativas = 0;
        System.out.println("Jogo de adivinhação");
        System.out.println("Você tem 5 tentativas para acertar o número aleatório!\n");


        while (numeroUsuario != numeroSecreto && tentativas < 5) {
            System.out.println("Digite um número de 1 a 100: ");
            numeroUsuario = scanner.nextInt();

            if (numeroUsuario <= 0 || numeroUsuario > 100) {
                System.out.println("O número precisa estar entre 1 e 100, tente novamente!\n");
            } else if (numeroUsuario > numeroSecreto) {
                System.out.println("Seu número é maior que o aleatório, tente novamente!");
                tentativas++;
                System.out.println("Você já utilizou " + tentativas + " tentativas\n");
            } else if (numeroUsuario < numeroSecreto) {
                System.out.println("Seu número é menor que o aleatório, tente novamente!");
                tentativas++;
                System.out.println("Você já utilizou " + tentativas + " tentativas\n");
            } else {
                System.out.println("Parabéns, você acertou o número secreto e ganhou o jogo!!");
                break;
            }

        }
        System.out.println("\nVocê perdeu, o número era: " + numeroSecreto);
    }
}


