package Question05;

public class Main {
    public static void main(String[] args) {

        // Create object of Calculator
        Calculator calc = new Calculator();

        // Expression 1: (3*4 + 5*7)^2
        int part1 = calc.multiply(3, 4);   // 3*4
        int part2 = calc.multiply(5, 7);   // 5*7
        int sum1 = calc.add(part1, part2); // (3*4 + 5*7)
        int result1 = calc.square(sum1);   // square

        // Expression 2: (4+7)^2 + (8+3)^2
        int sum2 = calc.add(4, 7);         // (4+7)
        int square1 = calc.square(sum2);   // (4+7)^2

        int sum3 = calc.add(8, 3);         // (8+3)
        int square2 = calc.square(sum3);   // (8+3)^2

        int result2 = calc.add(square1, square2);

        // Print results
        System.out.println("Result of Expression 1 = " + result1);
        System.out.println("Result of Expression 2 = " + result2);
    }
}