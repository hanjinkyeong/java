package chapter.chapter11_Object;
/*
	[toString()]
	object 클래스의 toString()
	객체의 정보를 문자열 형태로 반환하는 메서드
	
		구조
			클래스 이름 @ 해시코드
			ex. HUMAN@5e91993f
			
		*필요에 따라 객체의 정보를 보기 쉽게 출력하기 위해
		toString()을 오버라이딩하여 사용한다.
 */
public class C086_ToString {
	public static void main(String[] args) {
		
		//기본형 데이터
		int i = 1234;
		System.out.println(i);
		
		//객체
		Human kim = new Human(29,"김상형");
		System.out.println("===객체의 멤버 출력===");
		System.out.println(kim.age);
		System.out.println(kim.name);
		
		System.out.println("===객체 출력===");
		//내부적으로 toString() 호출
		System.out.println(kim);
		
		//직접 호출
		System.out.println(kim.toString());
	}
}
