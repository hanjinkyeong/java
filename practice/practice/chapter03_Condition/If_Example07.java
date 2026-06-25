package practice.practice.chapter03_Condition;

import java.util.Scanner;

public class If_Example07 {
	
	public static void main(String[] args) {
		/*
			주차 요금 계산
			
			주차 요금 규칙
			
			1. 기본요금 : 30분까지 2000원
			2. 30분 초과 시 10분마다 500원 추가
			3. 하루 최대 요금 : 20000원
			
			주차 시간을 입력받아 주차 요금을 계산하시오.
			
			실행 예
			주차 시간(분): 95
			주차 요금: 5500원
		*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.print("주차 시간(분): ");
		int time = scan.nextInt();
		int money = 2000+((time-30)/10)*500;
		
		if(time<=30){
			System.out.println("주차 요금 : 2000원");
		}else if(time>30){
			System.out.printf("주차 요금 : %d원",money+500);
		}if (money>=20000) {
			System.out.println("주차 요금 : 20000원");
		}
		
		
	}
}
