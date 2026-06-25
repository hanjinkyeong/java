package practice;

import chapter.chapter10__Abstraction.C;

import java.util.InputMismatchException;
import java.util.Scanner;

//사용자 정의 예외
class CustomException extends Exception{
	public CustomException(String message){
		super(message);
	}
}






class c{
	public void calc() throws CustomException{ //예외를 자길 호출한 애한테 던지겠다 (try구문으로 던져짐)
		//예외처리:
		//예외의 종류: 강제 발생 예외(checked Exception),
		//런타임 예외(unchecked Exception)
		//NullPointException, AE, ...
		Scanner sc = new Scanner(System.in);
		//무한반복
		while (true) {
			System.out.print("숫자 입력: ");
			int a = 10;
			//	int b = sc.nextInt(); //숫자가 아닌 것이 들어올 때 예외 발생
			//	System.out.println(a / b); //0으로 나누었을 때 예외 발생
			
			try {
				int b = sc.nextInt();
				if(b==0){
					System.out.println("0으로 나눌 수 없습니다.");
					//예외를 강제로 발생
					throw new RuntimeException("사용자 정의 예외 발생");
				}
				System.out.println(a / b);
				System.out.println("정상 처리");
				break;
			} /*catch (Exception e) {
			
			//	sc.nextLine(); // 버퍼 제거
			}*/ catch (InputMismatchException e) {
				System.out.println("숫자 입력 예외 발생");
				sc.next();//버퍼방지
				//sc.close();
			} catch (ArithmeticException e){
				System.out.println("나누기 예외 발생");
			} catch (Exception e) {
				System.out.println("예외 발생");
			}
		}
	}
}
public class B {
	public static void main(String[] args) throws CustomException{//throws CustomException 여기에 쓰던지 catch (Exception e)로 밑에 잡던지
		c c = new c();
		c.calc();
		/*
		try {
			c.calc();
		}catch...*/ //이렇게도 처리 가능함
	}
	
	
	
	//강제 예외 발생(0으로 나누면 안되기 때문에 b가 0이 올때를 강제발생시켜 예외처리)
	/*
	if(b==0){
		System.out.println("0으로 나눌 수 없습니다.");
		//예외를 강제로 발생
		throw new RuntimeException()
	}*/
}
