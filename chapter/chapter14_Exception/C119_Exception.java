package chapter.chapter14_Exception;
/*
	[ 예외처리 (Exception handling) ]
   프로그램 실행 중 발생할 수 있는 오류를 처리하여
   프로그램이 바정상적으로 종료되는 것을 막는것.
 */
public class C119_Exception {
	public static void main(String[] args) {
		int a = 2;
		int b = 0;
		int c;
		
		System.out.println("프로그램 시작");
		//1. 예외가 발생하는 코드
	//	c = a / b;
	//	System.out.println("결과: " + c);
		
		//2. 조건문으로 예외를 예방하는 방법
	//	if(b!=0) {
	//		c = a / b;
	//		System.out.println("결과: " + c);
	//	}else{
	//		System.out.println("0으로 나눌 수 없습니다.");
	//	}
		
		//3.try-catch를 이용한 예외 처리
		try{
			System.out.println("나눗셈 시도");
			c = a / b; //예외 발생 -> 예외 인스턴스 생성(jvm)
			System.out.println("결과: " + c);
		} catch (Exception e) {
			System.out.println("예외 발생!");
			System.out.println("예외 메세지: " + e.getMessage());
			System.out.println("0으로 나눌 수 없습니다.");
		}
		System.out.println("프로그램 종료");
	}
}
