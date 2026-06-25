package chapter.chapter00_Basic;

import java.util.Scanner;

public class C005_InputTest {
	public static void main(String[] args) {
		
		//입력 테스트
		Scanner scan = new Scanner(System.in); //객체를 만듬 , scan = 입력을 도와주는 객체를 저장하고있음
		
		//숫자 입력
		System.out.println("정수 입력: ");
		int num = scan.nextInt(); //입력 대기
		System.out.println(num);
		
		System.out.println("실수 입력: ");
		double d = scan.nextDouble();
		System.out.println(d);
		
		//문자열 입력
		System.out.println("이름 입력: ");
		String name = scan.next();
		System.out.println(name);
		
	}
}
