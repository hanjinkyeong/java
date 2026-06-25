package chapter.chapter14_Exception;
/*
	[ 멀티 catch ]
	서로 다른 여러 예외를 하나의 catch문에서 동시에 처리할 수 있는 문법
 */
public class C121_Exception3 {
	public static void main(String[] args) {
		int a =5;
		int b =2;
		int c;
		int[] ar = {1,2,3,4,5};
		
		System.out.println("프로그램 시작");
		
		try {
			System.out.println("1. 나눗셈 수행");
			c = a / b; //ArithmeticException 예외 발생
			System.out.println("c = " + c);
			
			System.out.println("2. 배열에 값 저장");
			ar[5] = 100;//ArrayIndexOutOfBoundsException 발생
		}catch (ArithmeticException | ArrayIndexOutOfBoundsException e){ //두개 한꺼번에 처리 가능
			System.out.println("산술 예외 또는 배열 인덱스 예외가 발생했습니다.");
			System.out.println("메세지: " + e.getMessage());
		}catch (Exception e){
			System.out.println("기타 예외 발생");
			System.out.println("메세지: " + e.getMessage());
		}
		System.out.println("프로그램 실행 완료");
	}
}
