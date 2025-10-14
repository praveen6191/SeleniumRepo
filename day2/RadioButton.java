package week3.day2;

public class RadioButton extends CheckBoxButton{
	
	// Define selectRadio() and unSelectRadio() methods in RadioButton class
	
	public void selectRadio() {
		System.out.println("Select the radio button");
	}
	
	public void unSelectRadio() {
		System.out.println("Unselect the radio button");
	}

	public static void main(String[] args) {
		
		RadioButton radio = new RadioButton();
		radio.selectRadio();
		radio.unSelectRadio();
		radio.selectCheckBox();
		radio.unSelectCheckBox();
		radio.clickButton();
	}

}
