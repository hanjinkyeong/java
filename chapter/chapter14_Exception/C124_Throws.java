package chapter.chapter14_Exception;
/*
	[ throws ]
	throws는 메서드에서 발생할 수 있는 예외를
	해당 메서드를 호출한 쪽으로 떠넘기는 키워드
 */
public class C124_Throws {
	public static void main(String[] args) {
		System.out.println("프로그램 시작");
		
		try {
			testMethod();
		}catch (Exception e){
			System.out.println("main에서 예외 처리");
			System.out.println("메세지: " + e.getMessage());
		}
		
		
		System.out.println("프로그램 종료");
	}
	public static void testMethod() throws Exception{ //method 뒤에 throws붙여야함
		System.out.println("testMethod() 실행");
		
		//예외 직접 발생
		throw new Exception("testMethod에서 예외 발생");
		
		
	/*	try {
			//예외 직접 발생
			throw new Exception("testMethod에서 예외 발생");
		}catch (Exception e){
			예외 처리 완료
		}*/
		//예외 직접 발생
	//	throw new Exception("testMethod에서 예외 발생"); //예외처리를 반드시 처리해야하는 인스턴스(안해주면 계속 빨간줄)
	
	}
}
