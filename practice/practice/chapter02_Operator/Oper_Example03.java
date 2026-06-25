package practice.practice.chapter02_Operator;

import java.util.Scanner;

public class Oper_Example03 {
	
	public static void main(String[] args) {
	
		/*
			각 자리수의 합 구하기
			
			출력예시
			0~999 사이의 정수를 입력하세요
			315
			각 자리수의 합: 9
		*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("0~999 사이의 정수를 입력하세요");
		int num = scan.nextInt();
		
		//int hundred = num / 100;
		//int ten = (num%100)/10;
		//int one = num%10
		//int sum = hundred + ten + one;
		//sout("각 자리수의 합 : "+ sum);
		
		int sum = 0;

    	// 각 자리수 분리
		sum += num % 10;      // 일의 자리
		num = num / 10;
		
		sum += num % 10;      // 십의 자리
		num = num / 10;
		
		sum += num % 10;      // 백의 자리
		
		System.out.println("각 자리수의 합: " + sum);
		
		/*
		
		315 % 10 = 5 → 일의 자리
		315 / 10 = 31
		31 % 10 = 1 → 십의 자리
		31 / 10 = 3
		3 % 10 = 3 → 백의 자리

		5 + 1 + 3 = 9
		*/
		
	}
}
