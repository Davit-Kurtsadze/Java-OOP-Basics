import java.util.Scanner;

// კლასი კვადრატული მატრიცის დიაგონალების დასამუშავებლად
class MatrixProcessor {
    private int[][] matrix;

    public MatrixProcessor(int[][] inputMatrix) {
        this.matrix = inputMatrix;
    }

    // მეორეხარისხოვანი დიაგონალის ზედა ელემენტების კვადრატების ჯამი
    public long sumSquaresAboveSecondary() {
        long sum = 0;
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i + j < n - 1) {
                    sum += (long) matrix[i][j] * matrix[i][j];
                }
            }
        }
        return sum;
    }

    // მეორეხარისხოვანი დიაგონალის ქვედა ელემენტების კვადრატების ჯამი
    public long sumSquaresBelowSecondary() {
        long sum = 0;
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i + j > n - 1) {
                    sum += (long) matrix[i][j] * matrix[i][j];
                }
            }
        }
        return sum;
    }
}

public class MatrixSecondaryDiagonalProcessor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[5][5];

        System.out.println("შემოიტანეთ 5x5 მატრიცის ელემენტები:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        MatrixProcessor processor = new MatrixProcessor(a);

        long aboveSum = processor.sumSquaresAboveSecondary();
        long belowSum = processor.sumSquaresBelowSecondary();

        System.out.println("\nზემოთ არსებული ელემენტების კვადრატების ჯამი: " + aboveSum);
        System.out.println("ქვემოთ არსებული ელემენტების კვადრატების ჯამი: " + belowSum);

        if (aboveSum > belowSum) {
            System.out.println("ზედა ნაწილის ჯამი მეტია.");
        } else if (belowSum > aboveSum) {
            System.out.println("ქვედა ნაწილის ჯამი მეტია.");
        } else {
            System.out.println("ჯამები ტოლია.");
        }
    }
}