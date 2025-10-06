import java.util.Scanner;
import java.lang.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Курица или яйцо?");
        System.out.println("1) Курица \n 2) Яйцо");
        Scanner scanner = new Scanner(System.in);
        int S = scanner.nextInt();
        new ChikenOrEgg(1,S);
        new ChikenOrEgg(2,S);
        new ChikenOrEgg(3,S);


    }
}