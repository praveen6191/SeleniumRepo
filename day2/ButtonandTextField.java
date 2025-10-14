package week3.day2;

import java.awt.Button;

public class ButtonandTextField extends WebElementInheritance {
	
	    // Method to simulate entering text into a text field
	    // Method to simulate submitting a form
	    public void submit() {
	        System.out.println("Form submitted via button.");
	    }
	    public void enterText(String text) {
	        System.out.println("Text entered: " + text);
	    }
	    
	    public static void main(String[] args) {
	    		        
	  //In the Button subclass, include a submit() method
	 // In the TextField subclass, include a getText() method
	    	
	    	ButtonandTextField element = new ButtonandTextField();
	    	element.click();
	    	element.sendKeys("Sample Text");
	    	element.submit();
	    	element.enterText("Hello World");
			
		}
		
	}