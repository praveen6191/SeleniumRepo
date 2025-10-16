package week3day4;

public class MissingElementUsingList {

	public static void main(String[] args) {
		
		int[] numbers = {1, 2, 3, 4, 10, 6, 8};

        // Find the maximum number in the array
		
        int max = numbers[0];
        for (int num : numbers) {
            if (num > max) {
                max = num;
            }
        }

        System.out.println("Missing numbers in the sequence:");
        
        // Check for missing numbers between 1 and max
        
        for (int i = 1; i <= max; i++) {
            boolean found = false;
            for (int num : numbers) {
                if (num == i) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println(i);
            }
        }
    }
}
