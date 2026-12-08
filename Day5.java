
public class Day5_LargestNumber {

    public static void main(String[] args) {

        int[] numbers = {10, 25, 8, 45, 32};

        int largest = numbers[0];

        for (int i = 1; i < numbers.length; i++) {

            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        System.out.println("Largest number is: " + largest);
    }
}
