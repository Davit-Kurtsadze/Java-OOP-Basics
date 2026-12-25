import java.util.Scanner;

// კლასი მატრიცის სვეტების ნამრავლების დასათვლელად
class MatrixProductCalculator {
    private int[][] matrix;

    public MatrixProductCalculator(int[][] matrix) {
        this.matrix = matrix;
    }

    // სვეტების ნამრავლების გამოთვლა და მინიმალურის ძებნა
    public long findMinColumnProduct() {
        int rows = matrix.length;
        int cols = matrix[0].length;
        long[] products = new long[cols];

        for (int j = 0; j < cols; j++) {
            long currentProduct = 1;
            for (int i = 0; i < rows; i++) {
                currentProduct *= matrix[i][j];
            }
            products[j] = currentProduct;
            System.out.println((j + 1) + "-ე სვეტის ნამრავლი: " + currentProduct);
        }

        long minProduct = products[0];
        for (int j = 1; j < cols; j++) {
            if (products[j] < minProduct) {
                minProduct = products[j];
            }
        }
        return minProduct;
    }
}

public class MatrixMinColumnProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[3][5];

        System.out.println("შემოიტანეთ 3x5 მატრიცის ელემენტები:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        MatrixProductCalculator calculator = new MatrixProductCalculator(a);

        long result = calculator.findMinColumnProduct();
        System.out.println("\nსვეტების ნამრავლებს შორის უმცირესია: " + result);
    }
}