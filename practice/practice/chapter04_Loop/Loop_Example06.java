package practice.practice.chapter04_Loop;

public class Loop_Example06 {
	/*
	1번 		2번
	*			*****
	**			****
	***			***
	****		**
	*****		*
	 */
	public static void main(String[] args) {
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {
				if(j<=i)
					System.out.print("*");
					else System.out.print(" ");
			}
			System.out.println();
		}
		
		System.out.println();
		
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {
				if(i<=j)
					System.out.print("*");
				else System.out.print(" ");
			}
			System.out.println();
		}
		
		
		//선생님 풀이
		//1-1
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j <=i ; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		System.out.println();
		//1-2
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {
				if(j<=i)
					System.out.print("*");
			}
			System.out.println();
		}
		System.out.println();
		//2-1
		for (int i = 5; i >0 ; i--) {
			for (int j = 0; j < i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		System.out.println();
		//2-2
		for (int i = 5; i >0 ; i--) {
			for (int j = 5; j >0 ; j--) {
				if(j<=i)
					System.out.print("*");
			}
			System.out.println();
		}
		
		
		
	}
	
	
	
	
}
