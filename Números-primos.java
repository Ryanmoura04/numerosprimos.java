import java.util.Scanner;

public class Aps {
     public static void main(String[] args) {
       try (Scanner sc = new Scanner(System.in)) {

        int X, count, N;
        N = sc.nextInt();

        for (int i = 0; i < N; i++) {
            count = 0;
            X = sc.nextInt();

            for (int j = 2; j < X; j++) {
                if( X % j == 0) {
                    count++;
                }
            }

            if (count == 0) {
                System.out.println(X + " É primo");
            }
            else {
                System.out.println(X + " Não é primo");
            }
        }
       }
        }
    }
