package chapter.chapter05_Method;

import java.util.Scanner;

public class C039_Method2 {
	public static void main(String[] args) {
		
		//메서드 호출
		//1. 매개변수x, 반환값x
		method01(); //return = 반환값
		
		//2. 매개변수x, 반환값o
		String result =method02();//문자열 메소드 호출
		System.out.println("method02 반환값: " + result);
		
		//3.매개변수o, 반환값x
		method03(100); //값을 안넣으면 err
		//int b = method03(100); //err
		
		//4. 매개변수o, 반환값o
		System.out.println("method04 반환값: " + method04(1,2));
		
		//진경 연습
		hjk01();
		hjk02();
		hjk03(7679);
		// hjk04(50,67); ->출력이 안됨, 값을 가지고있다뿐 출력문을 선언해야 나옴
		System.out.println(hjk04(50,67)); //출력문 선언
		Scanner scan = new Scanner(System.in);
		System.out.print("첫번째 수 입력: ");
		int a = scan.nextInt();
		System.out.print("두번째 수 입력: ");
		int b = scan.nextInt();
		hjk05(a,b);
		
	} //main===========================================================
	//메서드 정의
	public static void method01(){
		System.out.println("[method01]");
		System.out.println("실행만 하는 메서드");
	}
	//2.
	public static String method02(){ //문자열 메소드 정의
		System.out.println("[method02]");
		System.out.println("문자열을 반환하는 메서드");
		String result = "반환문자열";
		return result;
	}
	//3.
	public static void method03(int a){
		System.out.println("[method03}");
		System.out.println("전달받은 값: "+a);
	}
	//4.
	public static int method04(int a, int b){
		System.out.println("[method04]");
		int sum = a + b;
		return sum;
	}
	
	public static void hjk01(){
		System.out.println("한진경");
	}
	public static String hjk02(){
		System.out.println("한진경");
		String a = "ㅋㅋ";
		return a;
	}
	public static int hjk03(int number){
		System.out.println(number);
		return number;
	}
	public static int hjk04(int a, int b){
		int result = a*b;
		return result;
	}
	
	public static void hjk05(int a , int b){ //두 수의 크기를 비교해 작은 수 부터 큰 수 사이의 합을 구하는 식을 만드세요
		
		int result =0;
		
		if(a<b){
			for (int i = a; i <=b ; i++) {
				result += i;
			}
		}else if(a==b){
			System.out.print(a);
		}else{
			for (int i = b; i <=a ; i++) {
				result += i;
			}
		}
		System.out.println(result);
	}
	
	
}
