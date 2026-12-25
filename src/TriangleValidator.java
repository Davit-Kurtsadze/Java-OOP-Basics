import java.util.Scanner;

// კლასი სამკუთხედის თვისებების აღსაწერად
class Triangle {
    private double a, b, c;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    // სამკუთხედის არსებობის უტოლობის შემოწმება
    public boolean isValid() {
        return (a + b > c) && (a + c > b) && (b + c > a);
    }

    // ფართობის გამოთვლა ჰერონის ფორმულით
    public double getArea() {
        if (!isValid()) {
            return -1;
        }
        double p = (a + b + c) / 2.0; // ნახევარპერიმეტრი
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}

public class TriangleValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("შემოიტანეთ სამკუთხედის გვერდები:");
        System.out.print("a = ");
        double sideA = sc.nextDouble();
        System.out.print("b = ");
        double sideB = sc.nextDouble();
        System.out.print("c = ");
        double sideC = sc.nextDouble();

        Triangle myTriangle = new Triangle(sideA, sideB, sideC);

        if (myTriangle.isValid()) {
            double area = myTriangle.getArea();
            System.out.println("სამკუთხედი არსებობს.");
            System.out.printf("სამკუთხედის ფართობია: %.2f\n", area);
        } else {
            System.out.println("შეცდომა: ასეთი გვერდებით სამკუთხედი ვერ აიგება!");
        }
    }
}