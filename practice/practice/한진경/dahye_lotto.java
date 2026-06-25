package practice.practice.한진경;

import java.util.Random;
import java.util.Scanner;

public class dahye_lotto {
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
}
 */
		Scanner sc = new Scanner(System.in);
		Random random = new Random();
		
		// 변수 생성
		int ranNum;
		int[] arr = new int[6];
		System.out.print("받을 로또 게임의 개수를 입력해주세요 : ");
		int count = sc.nextInt();
		System.out.println("==========================");
		
		// count 수만큼 로또번호 생성
		for (int i = 0; i < count; i++) {
			System.out.print("*[" + (i + 1) + "]번 : ");
			for (int j = 0; j < arr.length; j++) {
				do {
					ranNum = random.nextInt(45);
				} while (checkNum(arr, ranNum + 1));
				arr[j] = ranNum + 1;
			}
			// 오름차순 정렬
			sortArr(arr);
			
			System.out.println(String.format("%2d %2d %2d %2d %2d %2d",
					arr[0], arr[1], arr[2], arr[3], arr[4], arr[5]));
			
		}
	}
	
	// 중복 제외 메서드
	public static boolean checkNum(int[] a, int b) {
		for (int i : a) {
			if (i == b) return true;
		}
		return false;
	}
	
	public static void sortArr(int[] arr) {
		for (int j = 0; j < arr.length - 1; j++) {
			for (int k = j; k < arr.length; k++) {
				if (arr[j] > arr[k]) {
					int temp = arr[j];
					arr[j] = arr[k];
					arr[k] = temp;
				}
			}
		}
	}
}