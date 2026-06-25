package chapter.chapter12_Generic;
/*
	[ 다중 타입 한정 ]
	<T extends A & B>
	
	의미
		제네릭 타입 T는 A타입도 만족해야 하고, B타입도 만족해야 한다
		즉, 두 인터페이스를 모두 구현한 클래스만 사용 가능하다.
 */
interface Printable {void print();}
interface Savable {void save();}

class Printer implements Printable, Savable{ //추상메서드가 되던지 오버라이드를 하면 err 사라짐
	
	@Override
	public void print() {
		System.out.println("문서를 출력합니다.");
	}
	
	@Override
	public void save() {
		System.out.println("문서를 저장합니다.");
	}
}

class Monitor implements Printable{
	@Override
	public void print() {
		System.out.println("화면에 표시합니다.");
	}
}

//Printable & Savable 두 조건을 모두 만족하는 타입만 받아서 쓰겠다
class Device<T extends Printable & Savable>{
	void use(T item){
		item.print();
		item.save();
	}
}
public class C105_GenericRange2 {
	public static void main(String[] args) {
		//두 인터페이스를 구현하고 있으므로 가능
		Device<Printer> dv = new Device<>();
		dv.use(new Printer());
		
		//Savable을 구현하지 않았으므로 컴파일 에러
//		Device<Monitor> dv2 = new Device<Monitor>(); //err
	}
}
