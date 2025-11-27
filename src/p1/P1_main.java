package p1;

public class P1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int result1 = squared(8); 
		int result2 = squared(-3);
		
		System.out.println(result1); 
		System.out.println(result2); 

	}

	public static int squared(int x) { 
		int sum = x + 1; 
		return sum * sum;
	}
}
