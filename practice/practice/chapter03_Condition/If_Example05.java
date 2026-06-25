package practice.practice.chapter03_Condition;

import java.util.Scanner;

public class If_Example05 {
	
	public static void main(String[] args) {
		/*
			[ 문제 ]
			연도를 입력받아 해당 연도가 평년인지 윤년인지 출력하세요.

			[ 윤년 판별 규칙 ]
			1. 4로 나누어 떨어지는 해는 윤년이다.
			2. 하지만 100으로 나누어 떨어지는 해는 평년이다.
			3. 단, 400으로 나누어 떨어지는 해는 윤년이다.

			[ 실행 예시 ]
			연도: 2024
			2024년은 윤년입니다.

			연도: 2023
			2023년은 평년입니다.
		 */
		
		Scanner scan = new Scanner(System.in);
		
		System.out.print("연도 : ");
		int year = scan.nextInt();
		
		if(year%400==0){
			System.out.println(year + "년은 윤년입니다.");
		}else if (year%100==0) {
			System.out.println(year + "년은 평년입니다.");
		} else if (year%4==0) {
			System.out.println(year + "년은 윤년입니다.");
		} else{
			System.out.println(year + "년은 평년입니다.");
		}
		
		
	}
}
