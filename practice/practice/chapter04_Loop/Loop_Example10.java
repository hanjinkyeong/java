package practice.practice.chapter04_Loop;

import java.util.Scanner;

public class Loop_Example10 {

	public static void main(String[] args) {
/*
 		피라미드의 높이를 입력을 받아 다음과 같이 출력하세요
 		1		2		3			4				5
 		*	    *		*			*				*
 			   ***     * *         * *             * *
 			          *****       *   *			  *   *
 			                     *******         *     *
 			                                    *********
 */
		Scanner scan = new Scanner(System.in);
		
		System.out.print("높이: ");
		int rows = scan.nextInt(); // 피라미드의 높이

        for (int i = 1; i <= rows; i++) {
            // 공백 출력
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }

            // 첫 번째 줄 또는 마지막 줄은 전체 별로 출력
            if (i == rows) {
                for (int k = 1; k <= 2 * i - 1; k++) {
                    System.out.print("*");
                }
            } else {
                // 그 외에는 첫 번째와 마지막 별만 출력하고 나머지는 공백으로 채움
                for (int k = 1; k <= 2 * i - 1; k++) {
                    if (k == 1 || k == 2 * i - 1) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
            }
            // 줄바꿈
            System.out.println();
        }
	}
}
