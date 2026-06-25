package practice.practice.chapter03_Condition;

import java.util.Scanner;

public class Switch_Example02 {
	
	public static void main(String[] args) {
/*
			사칙연산 계산기
			
			정수 2개와 연산자(+,-,*,/)를 입력받아 계산 결과를 출력하세요.
			단, 나눗셈에서 0으로 나누는 경우 오류 메시지를 출력합니다.
			
			실행 예
			연산자(+,-,*,/): +
			정수1 입력: 3
			정수2 입력: 10
			결과: 13
*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.print("연산자(+,-,*,/): ");
		String op = scan.next(); //String 변수 = scan.nextLine();
		System.out.print("num 1 : ");
		int num1 = scan.nextInt();
		System.out.print("num 2 : ");
		int num2 = scan.nextInt();
		
		switch (op) {
			case "+" -> System.out.println("결과: " + (num1 + num2));
			case "-"->
				System.out.println("결과: " + (num1 - num2));
			case "*"->
				System.out.println("결과: " + (num1 * num2));
			case "/"-> {
				if (num2 == 0) {
					System.out.println("0으로 나눌 수 없습니다.");
					break;
				}
				System.out.println("결과: " + ((double) num1 / num2));
			}
				default -> System.out.println("잘못 입력하셨습니다.");
		}
		
		
		
		
		
	}
}
