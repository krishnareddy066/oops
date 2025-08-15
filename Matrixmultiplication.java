import java.util.Scanner;

public class Matrixmultiplication {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of rows:");
        int r1 = sc.nextInt();
        System.out.println("enter no of columns :");
        int c1 = sc.nextInt();
        System.out.println("enter a matrix value :");
        int a[][] = new int[r1][c1];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("enter r2:");
        int r2 = sc.nextInt();
        System.out.println("enter c2:");
        int c2 = sc.nextInt();
        if (c1 != r2) {
            System.out.println("matrix multiplication is not possible \n enter valid matrix size");
            return;

        } else {
            System.out.println("enter b matrix values :");
            int b[][] = new int[r2][c2];
            for (int i = 0; i < b.length; i++) {
                for (int j = 0; j < b.length; j++) {
                    b[i][j] = sc.nextInt();
                }
            }

            int result[][] = new int[r1][c2];
            for (int i = 0; i < result.length; i++) {
                for (int j = 0; j < result.length; j++) {
                    for (int k = 0; k < r1; k++) {
                        result[i][j] += a[i][k] * b[k][j];

                    }

                }
            }
            System.out.println("the resultant matrix of a and b:");
            for (int i = 0; i < result.length; i++) {
                for (int j = 0; j < result.length; j++) {
                    System.out.print(result[i][j] + " ");
                }
                System.out.println();
            }

            sc.close();
        }
    }
}