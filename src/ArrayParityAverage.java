import java.util.Scanner;

// კლასი მასივის ინდექსების დასამუშავებლად
class ArrayProcessor {
    private int[] data;

    public ArrayProcessor(int[] inputData) {
        this.data = inputData;
    }

    // ლუწი ინდექსების საშუალო არითმეტიკული
    public double getEvenIndexAverage() {
        double sum = 0;
        int count = 0;
        for (int i = 0; i < data.length; i += 2) {
            sum += data[i];
            count++;
        }
        return sum / count;
    }

    // კენტი ინდექსების საშუალო არითმეტიკული
    public double getOddIndexAverage() {
        double sum = 0;
        int count = 0;
        for (int i = 1; i < data.length; i += 2) {
            sum += data[i];
            count++;
        }
        return sum / count;
    }
}

public class ArrayParityAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] b = new int[15];

        System.out.println("შემოიტანეთ 15 მთელი რიცხვი:");
        for (int i = 0; i < 15; i++) {
            System.out.print("b[" + i + "]: ");
            b[i] = sc.nextInt();
        }

        ArrayProcessor processor = new ArrayProcessor(b);

        double avgEven = processor.getEvenIndexAverage();
        double avgOdd = processor.getOddIndexAverage();

        System.out.println("\nლუწინდექსიანების საშუალო: " + avgEven);
        System.out.println("კენტინდექსიანების საშუალო: " + avgOdd);

        if (avgEven > avgOdd) {
            System.out.println("ლუწინდექსიანების საშუალო მეტია.");
        } else if (avgOdd > avgEven) {
            System.out.println("კენტინდექსიანების საშუალო მეტია.");
        } else {
            System.out.println("საშუალო მნიშვნელობები ტოლია.");
        }
    }
}