package chapter.chapter04_Loop;

public class C030_For3 {
	
	// 클래스 = 멤버변수 + 멤버메서드
	static int memberValue = 999;   //멤버 변수
	
	public static void main(String[] args) {
		/*
		 [변수의 유효 범위]
		1. 지역변수
		-메서드, if문, for문 등의 블록 안에서 선언되는 변수
		-선언된 블록 안에서만 사용 가능
		-블록이 끝나면 사용할 수 없다
		-블록이 끝나면 사용할 수 없다
		
		2. 전역변수 (멤버변수)
		- 클래스 내부, 메서드 밖에서 선언되는 변수
		- 클래스의 여러 메서드에서 사용 가능
		- 자동으로 기본값이 초기화됨
 		*/
		
		System.out.println("멤버변수 출력: "+memberValue);
		
		int outerValue = 10; //main메서드에 만들어진 지역변수
		System.out.println("main블록의 outerValue : "+ outerValue); //main메서드 안에서 쓰는 변수명
		
		if (true){
			System.out.println("if문 안에서 outerValue: "+outerValue);
			System.out.println("if문 안에서 mamberValue: "+memberValue);
			
			//if문 내에서도 지역변수를 만들 수 있다
			//if 블록 내부 지역변수
			int innerValue = 100;
			System.out.println("if문 안에서 innerValue: "+innerValue);
			
			for (int k = 0; k<2; k++){
				System.out.println("for문 안에서 outerValue: " + outerValue);
				System.out.println("for문 안에서 innerValue: " + innerValue);
				System.out.println("for문 안에서 k: " + k);
			}
		}
	//	System.out.println(innerValue); //err 밖에서 호출 안됨
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}
}
