import java.util.ArrayList;
import java.util.Scanner;

public class MenuDoWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> danhSachTen = new ArrayList<>();
        String tiepTuc;

        do {
            System.out.println("1.add name");
            System.out.println("2.delete name");
            System.out.println("3.change name");
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.println("ok da them");
                    break;
                case 2:
                    System.out.println("ok da xoa");
                    break;
                case 3:
                    System.out.println("ok da sua");
                    break;
                default:
                    System.out.println("chon tao lao");
            }

            System.out.println("===============================================");
            System.out.print("may co muon tiep tuc khong? (yes = tiep tuc, nhap bat ky de thoat) ");
            tiepTuc = sc.nextLine();

        } while (tiepTuc.equalsIgnoreCase("yes"));

        System.out.println("chuong trinh bug roi khoi run");
        sc.close();
    }
}


