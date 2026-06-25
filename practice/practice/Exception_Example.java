package practice.practice;

import java.util.Scanner;

/*
	[ 실습 ]
	주민등록번호를 입력받아 형식을 검사하는 프로그램을 작성하시오.
	조건
	1. 길이가 14자리가 아니면 LengthException 발생
	2. 7번째 문자가 '-'가 아니면 DashException 발생
	3. 예외 메세지를 출력하고 다시 입력받기
	4. 정상 입력 시 프로그램 종료

	출력예시
	주민등록번호를 입력하세요 (예: 980101-1234567 )
	980101
	*14자리를 입력해주세요.
	*-를 입력해주세요
	*정상입력 완료
 */
class LengthException extends Exception{
	//길이 예외 클래스
	public LengthException(String message){
		super(message);
	}
}
class DashException extends Exception{
	//하이픈 예외 클래스
	public DashException(String message){
		super(message);
	}
}
public class Exception_Example {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		while(true){
		try{
			System.out.print("주민등록번호를 입력하세요 (예: 980101-1234567): ");
			String ssn = scan.nextLine();
			
			checkSSN(ssn);
			System.out.println("정상 입력 완료");
			break;
			
		}catch (LengthException e){
			System.out.println(e.getMessage());
		}catch (DashException e){
			System.out.println(e.getMessage());
		}
			System.out.println("정상 입력 완료");
			break;
		
		
		//catch (Exception e){
	//		System.out.println(e.getMessage());
	//	}
		//throws 뒤에 Exception만 넣었을 때는 고차원 Exception 처리해야하기 때문에 저 구문을 넣어줘야 err 안걸림
		
	}
	
	}
	public static void checkSSN(String ssn) throws LengthException,DashException { //throws 뒤에 Exception만 넣어도됨
																					//다형성이다!
		if(ssn.length() != 14){
			throw new LengthException("* 14자리를 입력해주세요.");
		}
		if (ssn.charAt(6) != '-'){
			throw new DashException("* -를 입력해주세요.");
		}
	}
}
