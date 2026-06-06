import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SportsBike sb = new SportsBike();

        System.out.println("Enter the bike brand:");
        sb.brand = sc.nextLine();

        System.out.println("Enter the bike speed:");
        sb.speed = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter the bike model:");
        sb.model = sc.nextLine();

        sb.displayVehicleInfo();
        sb.displayBikeInfo();
        sb.displayModelInfo();

        sc.close();
    }
}