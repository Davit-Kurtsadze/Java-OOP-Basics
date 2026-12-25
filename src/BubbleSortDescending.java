import java.util.Scanner;
import java.util.Arrays;

// კლასი მასივის დასახარისხებლად
class ArraySorter {
    private int[] data;

    public ArraySorter(int[] inputData) {
        this.data = inputData;
    }

    // სორტირება კლებადობით მარტივი გაცვლის ალგორითმით
    public void sortBySimpleExchange() {
        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (data[j] < data[j + 1]) {
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
    }

    public void printArray(String message) {
        System.out.println(message + ": " + Arrays.toString(data));
    }
}

public class BubbleSortDescending {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] D = new int[13];

        System.out.println("შემოიტანეთ მასივის 13 ელემენტი:");
        for (int i = 0; i < 13; i++) {
            D[i] = sc.nextInt();
        }

        ArraySorter sorter = new ArraySorter(D);

        sorter.printArray("საწყისი მასივი");
        sorter.sortBySimpleExchange();
        sorter.printArray("დახარისხებული მასივი (კლებადობით)");
    }
}