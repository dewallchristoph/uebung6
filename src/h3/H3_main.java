package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = {1, 2, 3};
		int[] b = {1, 2, 4};
		int[] c = {1, 3, 2};
		int[] d = {1, 2};
		int[] e = {1, 2, 3};
		int[] f = {1, 1, 2};
		
		System.out.println(compareArraysVal(a, c)); 
		System.out.println(compareArraysVal(a, e)); 
		System.out.println(compareArraysVal(c, e)); 
		System.out.println(compareArraysVal(a, b));
		System.out.println(compareArraysVal(a, d));
		System.out.println(compareArraysVal(a, f));
		System.out.println(compareArraysVal(a, a)); 
	}

	public static boolean compareArraysVal(int[] a, int [] b) { 
		if (a.length != b.length) { 
			return false; 
		}
		
		for (int i = 0; i < a.length; i++) {
			int currentValue = a[i]; 
			int countInA = 0; 
			int countInB = 0; 
			
			for (int j = 0; j < a.length; j++) {
				if (a[j] == currentValue) { 
					countInA++; 
				}
			}
			
			for (int j = 0; j < b.length; j++) { 
				if (b[j] == currentValue) { 
					countInB++; 
				}
			}
			
			if (countInA != countInB) { 
				return false; 
			}
		}
		
		return true;
	}
}
