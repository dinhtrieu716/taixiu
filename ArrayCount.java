import java.util.Arrays;
import java.util.Scanner;

public class ArrayCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter cmm di");
        int cc = sc.nextInt();
        int[] cc3m = new int[cc]; 

        int sum = 0;
        for (int i = 0; i <= cc3m.length - 1; i++ ){
            System.out.println("Mang array [" + i + "]");
            cc3m[i] = sc.nextInt();
             
             sum += cc3m[i];

        }
        System.out.println(Arrays.toString(cc3m));
        System.out.println(sum);
       
        
    }
}
