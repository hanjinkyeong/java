package chapter.chapter08_Inheritance;
/*
	[상속]
	공통점을 가지고 있는 객체들끼리 어떤 관계를 나타내기 위함
	상속은 공통 기능은 재사용하고, 다른 부분만 확장하기 위한 구조
	
	부모(상위) 클래스의 멤버를 자식(하위) 클래스에 물려주어
	자식 클래스가 갖고 있는 것처럼 사용할 수 있다.
	 */
// 부모클래스, 상위클래스, 슈퍼클래스(다 같은말임)
class A {
	String name;
	private int age;
	
	public void method(){
		System.out.println("부모 메서드 실행");
		System.out.println(name + " 입니다.");
	}
}

//자식클래스, 하위클래스, 서브클래스
class B extends A {}

public class C070_inheritance {
	public static void main(String[] args) {
		A a = new A();
		a.name = "홍길동";
		a.method();
		
		B b = new B();
		b.name = "이순신";
		b.method();
	}
}
