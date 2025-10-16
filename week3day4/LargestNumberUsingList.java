package week3day4;

public class LargestNumberUsingList {

	public static void main(String[] args) {
		
		int[] data = {3,2,11,4,6,7};
		int largest = data[0];
		
		for (int i = 1; i < data.length; i++) {
			
			if (data[i]>largest) {
				largest = data[i];
			}
			
		}
		
		System.out.println("The largest number in the array is: " + largest);

	}

}
