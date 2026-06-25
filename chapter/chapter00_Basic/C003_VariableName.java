package chapter.chapter00_Basic;

public class C003_VariableName {
	public static void main(String[] args) {
		/*
		[변수의 명명규칙]
		1. 변수의 이름은 영문자나 숫자 사용
		2. 특수문자는 $,_만 사용가능
		3. 변수 이름은 숫자로 시작할 수 없음
		4. 자바에서 이미 사용중인 예약어는 사용 불가능
		
		[암묵적 규칙]
		1. 클래스 이름은 항상 대문자로 시작
		2. 변수 이름은 소문자로 시작
		3. 여러 단어로 이루어진 변수는 대문자로 구분
		4. 변수 이름은 의미 있는 단어를 사용
		 */
		
		//올바른 변수 명
		int num;
		int num2;
		int korScore;
		int mathScore;
		double totalScore;
		
		String studentName;
		
		//잘못된 변수명
	/*	int 1num; //숫자로 시작 불가
		int if;  //예약어 사용 불가
		int student-name; //- 사용 불가
		int #num; //# 사용 불가
	 */
		//변수 사용 예
		studentName = "홍길동";
		int studentAge = 20; //선언과 값을 동시에 하는 초기화
		
		System.out.println(studentName);
		System.out.println(studentAge);
		
	}
}
