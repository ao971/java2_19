package java2_12;
import java.util.Scanner;
public class Exp12_2_pass {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Exp12_2_key_line line = new Exp12_2_key_line();
		Exp12_2_key_warning warning = new Exp12_2_key_warning();
		Exp12_2_true tr = new Exp12_2_true();
		Exp12_2_false fl = new Exp12_2_false();
		
		
		
		String CorrectPass = "understand";
		
		while(true) {
			
		System.out.println("パスワードを入力してください:");
		line.println();
		warning.println();
		line.println();
	
		String input = sc.nextLine();
		
		if(input.equals(CorrectPass)) {
			tr.println();
			break;
			
		} else if(!input.equals(CorrectPass)) {
			fl.println();
		}
		
		}

	}

}
