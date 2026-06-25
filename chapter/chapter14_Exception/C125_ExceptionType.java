package chapter.chapter14_Exception;
/*
	[ 예외 종류 ]
	1. checked Exception : 컴파일러가 예외 처리를 강제한다.
		ex. IDException, SQLException, Exception ...
		반드시 try-catch 또는 throws가 필요
		
	2.Unchecked Exception : 컴파일러가 예외 처리를 강제하지 않는다.
		(실행 중 오류 발생)
		ex. AirthmeticException, NullpointerException,
		ArrayIndexOutOfBoundsException, NumberFormatException ...
		try-catch 없이도 컴파일이 가능
 */
public class C125_ExceptionType {
	public static void main(String[] args) {
		try{
			test1();
		}catch (Exception e){
			System.out.println("Checked Exception 처리");
		}
		
		test2();
	}
	
	//Checked Exception
	static void test1() throws Exception{
		throw new Exception("Checked Exception 발생");
	}
	
	//Unchecked Exception
	static void test2(){
		throw new RuntimeException("Unchecked Exception 발생");
	}
}
