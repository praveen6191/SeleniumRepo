package week3.day2;

public class LearnOverriding extends LearnOverloading{
	
	// Method Overriding - same method name with same parameters in parent and child class
	
	@Override
	public void reportStep(String msg, String status) {
		System.out.println("Overridden Message: " + msg + ", Overridden Status: " + status);
		}
	
	@Override
	public void reportStep(String msg, String status, boolean snap) {
		System.out.println("Overridden Message: " + msg + ", Overridden Status: " + status + ", Overridden Snapshot: " + snap);
		}
	
	public static void main(String[] args) {
		
		LearnOverriding obj = new LearnOverriding();
		obj.reportStep("Login successful", "PASS");
		obj.reportStep("Login failed", "FAIL", true);
		

	}

}
