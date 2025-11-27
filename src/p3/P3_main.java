package p3;

public class P3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Tests der ursprünglichen Methode:");
		
		int[] test1 = { 1, -4, -5, 5, -2}; 
		System.out.println("Test 1: " + methode(test1)); 
		
		int[] test2 = { 1, -4, -5, 4, -2}; 
		System.out.println("Test 2: " + methode(test2)); 
		
		int[] test3 = {5, 5, 5}; 
		System.out.println("Test 3: " + methode(test3)); 
		
		int[] test4 = {10}; 
		System.out.println("Test 4: " + methode(test4)); 
		
		int[] test5 = {3, 7, 2, 9, 1}; 
		System.out.println("Test 5: " + methode(test5)); 
		
		System.out.println(); 
		System.out.println("Test 1: " + methodeKorrigiert(test1));
		System.out.println("Test 2: " + methodeKorrigiert(test2));
		System.out.println("Test 3: " + methodeKorrigiert(test3));
		System.out.println("Test 4: " + methodeKorrigiert(test4)); 
		System.out.println("Test 5: " + methodeKorrigiert(test5));
		}
		
	public static int methode(int[] a) {
		int max = -1; 
		int k = a.length -1; 
		for (int i = 0; i < k; i++) { 
			for (int j = 0; j < k; j++) {
				if (a[j] > a[i]) { 
					max = a[j]; 
				}
			}
		}
		return max; 
	}
	
	public static int methodeKorrigiert(int[] a) {
		if (a.length < 2) {
			return -1; 
		}
		
	int max = Integer.MIN_VALUE; 
	int secondMax = Integer.MIN_VALUE; 
	
	for (int i = 0; i < a.length; i++) { 
		int absValue = Math.abs(a[i]); 
		if (absValue > Math.abs(max)) {
			max = a[i]; 
		}
	}
	for (int i = 0; i < a.length; i++) { 
		int absValue = Math.abs(a[i]);
		int absMax = Math.abs(max); 
		
		if (absValue < absMax) { 
			if (secondMax == Integer.MIN_VALUE || absValue > Math.abs(secondMax)) { 
				secondMax = a[i]; 
			} else if (absValue == Math.abs(secondMax)) { 
				if (a[i] > secondMax) {
					secondMax = a[i];
				}
			}
		} else if (absValue == absMax && a [i] != max) {
			if (secondMax == Integer.MIN_VALUE || absValue > Math.abs(secondMax)) {
			secondMax = a[i]; 
			} else if (absValue == Math.abs(secondMax) && a[i] > secondMax) { 
				secondMax = a[i]; 
			}
		}
	}
	
	if (secondMax == Integer.MIN_VALUE) {
		return -1; 
	}

	return secondMax;
	
	}

}
