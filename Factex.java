import java.util.*;

public class Factex {
    public int fact1(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        System.out.println("Factorial of the number: " + fact);

        return fact;
    }

    public static void main(String[] args) {
        Factex f = new Factex();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a num");
        int n = sc.nextInt();
        f.fact1(n);
        f.fact1(4);
        sc.close();
    }
}
