// public class Main {
//     public static void main(String[] args) {

//         System.out.println("Hello World");

//         System.out.println("Flipkart GRiD Challenge");

//         System.out.println("Day 1 - Java Baseline Assessment");
//     }
// }
// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.println("Addition of Two Numbers");

//         System.out.print("Enter first number: ");
//         int a = sc.nextInt();

//         System.out.print("Enter second number: ");
//         int b = sc.nextInt();

//         int sum = a + b;

//         System.out.println("Addition = " + sum);

//         sc.close();
//     }
// }

// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter a number: ");
//         int number = sc.nextInt();

//         if (number % 2 == 0) {
//             System.out.println("Even Number");
//         } else {
//             System.out.println("Odd Number");
//         }

//         sc.close();
//     }
// }
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.print("Enter third number: ");
        double c = sc.nextDouble();

        double average = (a + b + c) / 3;

        System.out.println("Average = " + average);

        sc.close();
    }
}