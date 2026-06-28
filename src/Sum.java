import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number: ");
        int n = sc.nextInt();
        for (int i = 2; i <=n-1; i++) {
            if (n%i ==0){
                System.out.println("Composite Number");
            }

        }

    }
}
