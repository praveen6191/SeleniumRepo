package week3day3;

public abstract class CanaraBank implements Payments {
	

	public void recordPaymentDetails() {
		System.out.println("Record payment details in Canara Bank");
		
	}
	
	@Override
	public void cashOnDelivery() {
		System.out.println("Cash on delivery in Canara Bank");
		
	}
	
	@Override
	public void upiPayment() {
		System.out.println("UPI payment in Canara Bank");
		
	}
	
	@Override
	public void cardPayment() {
		System.out.println("Card payment in Canara Bank");
		
	}
	
	@Override
	public void netBanking() {
		System.out.println("Net banking in Canara Bank");
	}
	
	
      public static void main(String[] args) {
    	  
		
	}

}
