package chess;

public class CheckInput {
	
	public static boolean checkCoordinateValidity(String input){
		char x = input.charAt(0);
		char y= input.charAt(1);
		if (x < '1' || x > '8' || y < 'a' || y > 'h' || input.length() !=2){
			return false;
		}
		return true;
	}
}
