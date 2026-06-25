package practice.practice.chapter03_Condition;

import java.util.Scanner;

public class Switch_Example03_1 {
	/*
			자판기 프로그램
			
			메뉴
			1. 콜라   (1500원)
			2. 사이다 (1400원)
			3. 커피   (1200원)
			4. 물     (800원)
			
			돈과 메뉴번호를 입력받아 음료와 거스름돈을 출력하세요.
			
			실행 예
			금액 입력: 2000
			메뉴 선택(1~4): 1
			콜라가 나왔습니다.
			거스름돈: 500원
		*/
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		int m,b;
		int c = 0;
		String result="";
		System.out.print("금액 입력: ");
		m = scan.nextInt();
		System.out.print("메뉴 선택(1-4): ");
		b = scan.nextInt();
		
		switch (b){
			case 1:
				result = "콜라가 ";
				c = m - 1500;
				break;
			case 2:
				result = "사이다가 ";
				c = m - 1400;
				break;
			case 3:
				result = "커피가 ";
				c = m - 1200;
				break;
			case 4:
				result = "물이 ";
				c = m - 800;
				break;
			default:
				result = "아무것도 안";
				c = m - 0;
				break;
		}
		System.out.println(result + "나왔습니다.\n거스름돈: "+ c +"원");
		
		
	}
	
	
}
