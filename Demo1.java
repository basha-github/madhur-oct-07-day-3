import java.util.Scanner;

public class Demo1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter char");
		char ch = sc.next().charAt(0);

		if(ch >'A' && ch <='Z'){
			
		}
		
		switch (ch) {

		case 'a':
		case 'e':
			
		case 'i':
			
		case 'o':
			
		case 'u':
			System.out.println("Ovwel");
			break;
		default:System.out.println("Non Ovwel");

		}

	}

}
