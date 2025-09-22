import java.util.Scanner;

public class CountDoWhileLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Start: ");
        int start = sc.nextInt();

        System.out.print("End: ");
        int end = sc.nextInt();

        int i = start; 

        do {
            System.out.print(i + " ");
            i++;
        } while (i <= end);

        sc.close();
    }
}
