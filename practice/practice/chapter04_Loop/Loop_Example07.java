package practice.practice.chapter04_Loop;

public class Loop_Example07 {
	public static void main(String[] args) {
		/*
		3번		4번
		   *	*****
		  **	 ****
		 ***	  ***
		****	   **
	   *****		*
		 */
		
		for (int i = 5; i >0 ; i--) {
			for (int j = 1; j <=5; j++) {
				if(j<i)
					System.out.print(" ");
				else System.out.print("*");
			}
			System.out.println();
		}
		System.out.println();
		
		
		
		for (int i = 0; i <5  ; i++) {
			for (int j = 1; j <= 5; j++) {
				if(i<j)
					System.out.print("*");
				else System.out.print(" ");
			}
			System.out.println();
		}
		System.out.println();
		
		//선생님 풀이
		//3-1 //따로 따로 출력
		for (int i = 1; i <=5 ; i++) {
			for (int j = 1; j <=5-i ; j++) {
				System.out.print(" ");
			}
			for (int k = 1; k <=i ; k++) {
				System.out.print("*");
			}
			System.out.println();
		}
		System.out.println();
		//3-2 if문으로
		for (int i = 4; i >=0 ; i--) {
			for (int j = 0; j < 5; j++) {
				if(j<i)
					System.out.print(" ");
				else
					System.out.print("*");
			}
			System.out.println();
		}
		System.out.println();
		//3-3 공백과 별 출력을 한꺼번에
		for (int i = 1; i <=5 ; i++) {
			System.out.print(" ".repeat(5-i));
			System.out.println("*".repeat(i));
		}
		System.out.println();
		//3-4
		/* printf는 출력만 도와줌,
			[ printf 출력 서식 ]
			%b: boolean 형식으로 출력
			%d: 정수 형식으로 출력
			%f: 실수 형식으로 출력
			%c: 문자 형식으로 출력
			%s: 문자열 형식으로 출력
		 */
		for (int i = 1; i <=5 ; i++) {
			System.out.printf("%5s\n","*".repeat(i));//우측 정렬
			//System.out.printf("%-5s\n","*".repeat(i));//좌측 정렬
		}
		System.out.println();
		
		//4-1
		for (int i = 5; i >=1 ; i--) {
			for (int j = 1; j <=5-i; j++) {
				System.out.print(" ");
			}
			for (int k = 1; k <=i ; k++) {
				System.out.print("*");
			}
			System.out.println();
		}
		System.out.println();
		//4-2
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {
				if(j<i)
					System.out.print(" ");
				else
					System.out.print("*");
			}
			System.out.println();
		}
		System.out.println();
		//4-3
		for (int i = 5; i >=1 ; i--) {
			System.out.print(" ".repeat(5-i));
			System.out.println("*".repeat(i));
		}
		System.out.println();
		//4-4
		for (int i = 5; i >=1 ; i--) {
			System.out.printf("%5s\n","*".repeat(i));
		}
	}
}
