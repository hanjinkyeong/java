package practice.practice.chapter04_Loop;

public class Loop_Example08 {

	public static void main(String[] args) {
/*
		1번				  2번
		    *		      *********
		   ***		 	   *******
		  *****	            *****
		 *******             ***
		*********             *
 */
		//1-1
		for (int i = 1; i <= 5; i++) {
			for (int j = 0; j < 5-i; j++) {
				System.out.print(" ");
			}
			for (int k = 0; k < 2*i-1; k++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		//1-2
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j < 5 + i; j++) {
                if (j <= 5 - i)		// 공백 출력
                    System.out.print(" ");
                else				// 별 출력
                    System.out.print("*");
            }
            System.out.println();
        }
		
		//1-3
        for (int i = 1; i <= 5; i++) {
            // 공백과 별을 포매팅해서 출력
            String spaces = " ".repeat(5 - i);
            String stars = "*".repeat(2 * i - 1);
            System.out.println(spaces + stars);
        }
		System.out.println("==========");
		
		//2-1
		for (int i = 5; i >= 1; i--) {
			for (int j = 5-i; j > 0; j--) {
				System.out.print(" ");
			}
			for (int k = 2*i-1; k > 0; k--) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		//2-2
		for (int i = 5; i >= 1; i--) {
            for (int j = 1; j < 5 + i; j++) {
                if (j <= 5 - i)		// 공백 출력
                    System.out.print(" ");
                else				// 별 출력
                    System.out.print("*");
            }
            System.out.println();
        }
		
		//2-3
		for (int i = 5; i >= 1; i--) {
            // 공백과 별을 포매팅해서 출력
            String spaces = " ".repeat(5 - i);
            String stars = "*".repeat(2 * i - 1);
            System.out.println(spaces + stars);
        }

	}

}
