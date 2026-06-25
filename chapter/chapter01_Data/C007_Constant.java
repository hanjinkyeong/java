package chapter.chapter01_Data;

public class C007_Constant {
	public static void main(String[] args) {
		
		/* [ 상수 (Constant) ]
		1. 한 번 값이 저장되면 변경할 수 없는 변수
		2. final 키워드를 사용하여 선언
		3. 보통 이름을 " 대문자+언더스코어(_)"로 작성
		(일반 변수와 구분하기 위해서)
		
		ex. PI, MAX_SIZE, TAX_RATE
		 */
		
		//변수 초기화
		final double a = 3.14;
		System.out.println(a);
//		a = 5.0;  //오류 (컴파일 에러)
		
		final double RATE = 3.28;  //이자율
		int deposit = 10000;       //예금 금액
		
		System.out.println("이자율: "+ RATE + "%");
		System.out.println("1년 후 이자: " + deposit * RATE / 100 + "원");
		
		/* [ 리터럴 (Literal) ]
		프로그램에서 직접 작성한 "값 자체"
		변수에 저장되거나 수식에 바로 사용됨
		
		ex. 10, 3.14, 'A', "Hello', true
		 */
		
		final double PI = 3.14; //PI = 상수, 3.14 = 리터럴
		int number = 10000; // number = 변수, 10000 = 리터럴
		String name = "박영희"; //name = 변수, "박영희' = 리터럴
	}
}
