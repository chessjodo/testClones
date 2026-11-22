public class CloneTest {

    // Original function
    public static int sumOfEvens(int[] numbers) {
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                sum += numbers[i];
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] data = {1, 2, 3, 4, 5, 6};
        System.out.println(sumOfEvens(data)); // prints 12
    }
}