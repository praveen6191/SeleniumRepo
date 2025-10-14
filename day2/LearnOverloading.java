package week3.day2;

public class LearnOverloading {
	
	// Method Overloading - same method name with different parameters
	
	public void reportStep(String msg, String status) {
		System.out.println("Message: " + msg + ", Status: " + status);
	}
	
	public void reportStep(String msg, String status, boolean snap) {
		System.out.println("Message: " + msg + ", Status: " + status + ", Snapshot: " + snap);
	}
	
	public static void main(String[] args) {
		LearnOverloading obj = new LearnOverloading();
		obj.reportStep("Login successful", "PASS");
		obj.reportStep("Login failed", "FAIL", true);
		


	}

}
