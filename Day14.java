
public class Day14 {
    public static void main(String[] args) {

        int[] numbers = {25, 10, 45, 30, 60, 15};

        int largest = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        System.out.println("Numbers in the Array:");

        for (int num : numbers) {
            System.out.print(num + " ");
        }

        System.out.println("\nLargest Number: " + largest);
    }
}
