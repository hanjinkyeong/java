package practice.practice.chapter07_Array;

import java.util.Scanner;

public class Array_Example06 {//많이어려움
	
	public static void main(String[] args) {
/*
	로또 생성
	보너스 번호를 제외한 6개의 난수를 생성하는 코드 작성하기
	  1. 입력받은 개수만큼의 게임 생성
	  2. 1게임마다 생성되는 6개의 숫자는 1 ~ 45 범위의 랜덤한 정수
	  3. 중복되는 숫자 X
	  4. 작은 수 부터 출력되도록 정렬
	  5. 문자열 format 출력
	
	출력결과
		받을 로또 게임의 개수를 입력해주세요: 5
		===========================
		 *[1]번 :  5 14 25 27 42 44
		 *[2]번 :  9 15 16 17 24 27
		 *[3]번 :  5 17 29 32 40 41
		 *[4]번 :  1  7  9 20 34 44
		 *[5]번 :  1  7 22 26 35 38
 */
		
		Scanner scan = new Scanner(System.in);
		System.out.print("받을 로또 게임의 개수를 입력해주세요: ");
		int game = scan.nextInt();
		System.out.println("===========================");
		
		int[] lotto = new int[6];
		
		int s = 0;
		while (s < game) {
			//System.out.print("*[" + (s + 1) + "]번: ");
			System.out.printf("*[%d]번: ", s + 1);
			
			int[] check = new int[46];
			
			int j = 0;
			while (j < 6) {
				int num = (int) (Math.random() * 45) + 1;
				if (check[num] == 0) {
					lotto[j] = num;
					check[num] = 1;
					j++;
				}
			}
			for (int i = 0; i < 6; i++) {
				for (int k = 0; k < 5; k++) {
					if (lotto[k] > lotto[k + 1]) {
						int temp = lotto[k + 1];
						lotto[k + 1] = lotto[k];
						lotto[k] = temp;
					}
				}
			}
			
			
			for (int l = 0; l < 6; l++) {
				System.out.print(lotto[l] + " ");
			}
			System.out.println();
			
			s++;
		}
		
		
	}
	
}