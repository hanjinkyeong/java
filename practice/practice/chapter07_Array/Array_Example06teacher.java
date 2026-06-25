package practice.practice.chapter07_Array;

import java.util.Scanner;

public class Array_Example06teacher {
	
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
		Scanner scan = new Scanner(System.in);						//입력받기 위한 Scanner 객체 생성
		System.out.print("받을 로또 게임의 개수를 입력해주세요: ");
		int num = scan.nextInt();									//입력받은 숫자를 저장
		int cnt = 1;												//코드 실행의 카운트값
		System.out.println("===========================");
		
		while(cnt <= num) {											//1부터 받고 싶은 게임의 개수만큼을 반복
			int[] lotto = new int[6];								//로또므로 번호 6개짜리 배열 생성
			
			//난수 6개 배열에 저장
			for (int i = 0; i < lotto.length; i++) {
				lotto[i] = (int)(Math.random()*45 + 1);				//Math.random()을 통해 1~45 사이의 난수 생성
				
				//중복제거
				for (int j = 0; j < i; j++) {
					if(lotto[i] == lotto[j]) {
						i--;					//이전과 중복된 값이 있다면 해당 배열의 방에 다시 새로운 숫자를 생성하여 저장
						break;
					}
				}
			}
			
			// 정렬
			for (int i = 0; i < lotto.length - 1; i++) {
				for (int j = 0; j < lotto.length - 1 - i; j++) {
					if (lotto[j] > lotto[j + 1]) {
						int temp = lotto[j];
						lotto[j] = lotto[j + 1];
						lotto[j + 1] = temp;
					}
				}
			}
			
			/*
				배열을 다루기 위한 다양한 유틸리티 메서드를 제공하는 클래스
				copyOf, equals, deepEquals, sort, toString ...
			 */
//			Arrays.sort(lotto);			// 정렬
			
			//배열의 각 요소를 출력
			System.out.printf(" *[%2d]번 : ", cnt);
			for (int k = 0; k < lotto.length; k++) {
				System.out.printf("%2d ", lotto[k]);
			}
			System.out.println();
			
			cnt++;			//카운트값을 증가
			
			/*
			 	printf 메서드는 자바에서 포맷된 문자열을 출력하는 데 사용
			 	* 형식 지정자
					여러 형식 지정자가 있으며, 자주 사용되는 몇 가지를 예
					
					%d: 정수 (10진수)
					%f: 부동 소수점 숫자
					%s: 문자열
					%c: 문자
					%x: 정수 (16진수)
					%o: 정수 (8진수)
					%n: 플랫폼에 의존적인 줄 바꿈 (newline)
				
			 */
		}

		// 연습
//		System.out.printf("숫자출력[기본] : %d\n", 33);
//		System.out.printf("숫자출력[채움] : %05d\n", 33);
//		System.out.printf("숫자출력[왼쪽] : %-5d\n", 33);
	}
	
}
