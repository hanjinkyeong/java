package practice.practice.chapter00_Basic;

import java.util.Scanner;

public class Basic_Example002 {
	public static void main(String[] args) {
		/*
		이름, 나이, 키를 입력받아 출력하세요.
		입력
		  이름: 홍길동
		  나이: 20
		  키: 188.9
		  출력결과
		  이름은 홍길동이고 나이는 20세, 키는 188.9cm입니다.
		 */
		
	/*	Scanner sc = new Scanner(System.in);
		
		System.out.print("이름: ");
		String text = sc.nextLine();
		
		int num;
		System.out.print("나이: ");
		num = sc.nextInt();
		
		Double dNum;
		System.out.print("키: ");
		dNum = sc.nextDouble();
		
		System.out.print("이름은 "+text+"이고, "+"나이는 "+num+"세, "+"키는 "+dNum+"cm입니다.");
//		System.out.print("이름은 "+text+"이고, ");
//		System.out.print("나이는 "+num+"세, ");
//		System.out.print("키는 "+dNum+"cm입니다.");*/
		
		Scanner sc = new Scanner(System.in);
		
	String name;
	int age;
	double height;
		
		System.out.print("이름: ");
		name = sc.nextLine();
		System.out.print("나이: ");
		age = sc.nextInt();
		System.out.print("키: ");
		height = sc.nextDouble();
		
		//결과 출력
		System.out.println("이름은 "+name+"나이는 "+age+"세, "+"키는 "+height+"cm입니다.");
	}
}
