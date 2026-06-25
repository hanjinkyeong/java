package chapter.chapter08_Inheritance;
/*
	[ 메서드 오버라이딩 ]
	상속 관계에 있을 경우, 부모 클래스의 메서드를 자식클래스에서 재정의하는 것
	
	조건
		1. 상속관계에서만 가능하다
		2. 메서드 이름이 같아야한다.
		3. 매개변수의 타입, 개수, 순서가 같아야한다.
		4. 리턴 타입이 같아야한다.
		5. 접근제어자는 부모와 같거나 더 넓어야 한다.
		
	*부모 타입의 참조변수로 자식 객체를 참조하면 오버라이딩된 자식 메서드가 호출된다.
 */

class AA {
	public void method(){ //엄마클래스
		System.out.println("부모 클래스의 method()");
	}
}
class BB extends AA{
	@Override //오버라이딩 표시
	public void method() {//자식은 엄마 구조와 같아야함 method(String a) 이런건 안됨
		System.out.println("자식 클래스의 method()");
	}
}

public class C072_Overriding1 {
	public static void main(String[] args) {
		//다형적 변수
		//참조타입 변수명 = new 생성타입();
		AA aa = new AA();
		AA ab = new BB(); //다형적 변수
		BB bb = new BB();
		
		aa.method();
		ab.method();
		bb.method();
		
	}
}
