package week3.day2;

public class FireFox extends Chrome{
	
	// Define takeSnap() and clearCookies() methods in FireFox class
	
	public void takeSnap() {
		System.out.println("Take snapshot in FireFox browser");
	}
	
	public void clearCookies() {
		System.out.println("Clear cookies in FireFox browser");
	}
	

	public static void main(String[] args) {
				
		FireFox firefox = new FireFox();
		firefox.takeSnap();
		firefox.clearCookies();
		

	}

}
