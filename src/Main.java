import java.sql.Array;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

//    1
//        int start = 0;
//        int[] numbers = new int[5];
//        for (int i = 0; i < numbers.length; i++) {
//            start += 10;
//            numbers[i] = start;
//            System.out.println(numbers[i]);
//        }

//        2
//        int[] vetor = new int[10];
//        int count = 0;
//
//        for (int i = 0; i < vetor.length; i++) {
//            System.out.println("Informe um numero");
//            int userNumber = sc.nextInt();
//
//            count += userNumber;
//            vetor[i] = userNumber;
//        }
//        System.out.println(count);

//        3
//        int[] vetor = new int[4];
//        int count = 0;
//
//        for (int i = 0; i < vetor.length; i++) {
//            int userNumber = sc.nextInt();
//
//            vetor[i] = userNumber;
//            count += userNumber;
//        }
//        System.out.println(count);

//        4
//        int[] vetor = new int[6];
//        int maiorNumero = 0;
//
//        for (int i = 0; i < vetor.length; i++) {
//
//            System.out.println("Informe um numero: ");
//
//            int usernumber = sc.nextInt();
//            vetor[i] = usernumber;
//
//            if (usernumber > maiorNumero) {
//                maiorNumero = usernumber;
//                System.out.println("Maior numero informado " + maiorNumero);
//            };
//        }

//        5
//        int[] vetor = new int[10];
//        int contaPares = 0;
//
//        for (int i = 0; i < vetor.length; i++) {
//            System.out.println("Digite um numero: ");
//            int numeroUsuario = sc.nextInt();
//            vetor[i] = numeroUsuario;
//
//            int calculo = numeroUsuario % 2;
//            if (calculo == 0){
//                contaPares += 1;
//            }
//        }
//        System.out.println("Foi digitado " + contaPares + " numero(s) par(es)");


//        6
//        int[] vetor = new int[8];
//
//        for (int i = 0; i < vetor.length; i++) {
//            int numeroSecreto = new Random().nextInt(5) + 1;
//           vetor[i] = numeroSecreto;
//        }
//
//        System.out.println("Informe um numero que voce acredita que possa estar dentro do vetor");
//
//        for (int i = 0; i < vetor.length; i++) {
//            int numeroUsuario = sc.nextInt();
//
//           if (vetor[i] == numeroUsuario) {
//               System.out.println("Acertou");
//           } else {
//               int resta = vetor.length - 1;
//               System.out.println("Tentativas restantes " + resta);
//           }
//        }

//        7
//        int[] vetor1 = new int[5];
//        int[] vetor2 = new int[5];
//        int start = 0;
//
//        for (int i = 0; i < vetor1.length; i++) {
//            vetor1[i] = new Random().nextInt(5) + 1;
//        }
//
//        for (int i = 4; i != -1; i--) {
//            vetor2[start] = vetor1[i];
//
//            System.out.println("Primeiro vetor: " + vetor1[i]);
//            System.out.println("Segundo vetor: " + vetor2[start]);
//            start += 1;
//        }

//        8
        int[] numeros = new int [10];
        System.out.println("Informe 10 valores");

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = sc.nextInt();

        }
    }
}