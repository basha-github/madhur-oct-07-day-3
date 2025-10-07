import java.util.Scanner;

public class Demo2 {

	public static void main(String[] args) {
		int r =0;
		Scanner sc = new Scanner(System.in);
		
		do {
				System.out.println("enter week no");
				int wn = sc.nextInt();// 1 2 3 ... 7
		
				String[] weekNames = { "Monday", "TuesDay", "WednesDay", "ThursDay", "FriDay", "Saturday", "Sunday" };
		
				// weekNames[0]
				String res = "";
				/*
				 * if(wn >=1 && wn<=7) { res =weekNames[wn-1]; } else { res = "not a week"; }
				 */
				res = wn >= 1 && wn <= 7 ? weekNames[wn - 1] : "not a week";// 1-1
				System.out.println(res);
				System.out.println("do u want to repeat.. Press 1 or press any no");
				r = sc.nextInt();
		}while(r ==1);
	}

}
