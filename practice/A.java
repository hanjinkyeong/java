package practice;
// 실행 단축키 ctrl + shift + f10
public class A { // 묵시적 생성자
	//필드(멤버변수)
	int a = 10;
	//생성자(묵시적, 명시적으로 두가지 있다)
	//1. 생성자명과 클래스명은 같다
	//2. 리턴타입이 없다
	public A(){} //--명시적 생성자 : 자동으로 만들어진 컴파일러가 아닌 사용자가 만든 것이기 때문에 명시적 생성자에 해당
	
	//메서드
	public void add2(int a) {
		this.a = a; // 받은 파라미터 선언 후 사용해야함
	}
	
//	A(데이터 타입) a(변수명) = new A();
	//생성자 호출 방법
//	A b = new A(); -- a와 다른 인스턴스이다 (다른 공간에 하나 더 만들어진거라서)
	//인스턴스화라고 한다
	
	public static void main(String[] args) {
		A a = new A();
		System.out.println("a의 값:" + a.a); //10
	}
	
	
}
