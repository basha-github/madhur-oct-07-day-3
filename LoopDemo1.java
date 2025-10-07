
public class LoopDemo1 {

	public static void main(String[] args) {

		
		// do... while
		// while
		// for
		
		int i= 10;
		while(i<=5) {
			System.out.print(i+" ");
			i++;
		}
		System.out.println(" from do while...");
		do {
			System.out.print(i+" ");
			i++;
		}while(i<=5);
		System.out.println("ends..");
		
		int k=1;
		while(10 > 2) {
			System.out.println(k);
			k= k+2;
			if(k== 5) break;
		}
		
		
	}

}
