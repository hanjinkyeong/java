package practice.practice.chapter02_Operator;

import java.util.Scanner;

public class Oper_Example01 {
	
	public static void main(String[] args) {
		
		/*
		 [문제]
		 상품 가격과 받은 금액을 입력받아 거스름돈을 계산하여 출력하시오.

		 [입력 예]
		 받은 금액 : 10000
		 상품가격 : 1500

		 [출력 예]
		 거스름돈 : 8500
		*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.print("받은 금액 : ");
		int num = scan.nextInt();
		System.out.print("상품 가격 : ");
		int price = scan.nextInt();
		
		System.out.println("거스름돈 : "+ (num - price));
	}
}
