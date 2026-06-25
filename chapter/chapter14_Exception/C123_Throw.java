package chapter.chapter14_Exception;

import java.util.Scanner;

/*
	[ throw ]
	Throw는 개발자가 직접 예외를 발생시키는 키워드
	지금까지의 예외는 대부분 JVM이 자동으로 발생시켰음.
 */
public class C123_Throw {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.print("나이를 입력하세요: ");
		int age = scan.nextInt();
		
		try{
			if(age < 0){
				throw new Exception("나이는 음수가 될 수 없습니다.");
			}
			System.out.println("입력한 나이: " + age);
		}catch (Exception e){
			System.out.println("예외 발생!");
			System.out.println(e.getMessage());
		}
		System.out.println("프로그램 종료");
	}
}
