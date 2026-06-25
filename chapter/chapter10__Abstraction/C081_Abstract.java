package chapter.chapter10__Abstraction;
/*
	[ 추상 클래스 ]
	구성 요소
		- 멤버 변수
		- 생성자
		- 일반 메서드
		- 추상 메서드
		
		특징
		1. 클래스 앞에 abstract 예약어를 붙인다.
		2. 추상 메서드(구현부가 없는 메서드)를 가질 수 있다.
		3. 추상 클래스는 객체를 직접 생성할 수 없다.
		4. 상속을 통해서만 사용할 수 있다.
		5. 하위 클래스는 추상 메서드를 반드시 오버라이딩해야 한다. -> 필수
		(오버라이딩 하지 않으면 하위 클래스도 abstract가 되어야 함)
 */

abstract class Animal{
	
	//멤버 변수
	String name;
	//생성자
	Animal(String name){
		this.name = name;
	}
	//일반 메서드
	void alive(){
		System.out.println(name + "은(는) 생물입니다.");
	}
	
	//추상 메서드
	abstract void move(); //미완성된 메서드
}
class Human extends Animal{ //오버라이딩 안하거나 앞에 abstract 안붙으면 err
	Human(String name){super(name);}
	
	@Override
	void move() {//move는 구현부가 없기 때문에 반드시 생성
		System.out.println(name + "은(는) 두 발로 걷습니다.");
	}
}
class Tiger extends Animal{
	Tiger(String name){super(name);}
	
	@Override
	void move() {//move는 구현부가 없기 때문에 반드시 생성
		System.out.println(name + "은(는) 네 발로 뜁니다.");
	}
}

class Eagle extends Animal{
	Eagle(String name){super(name);}
	
	@Override
	void move() {//move는 구현부가 없기 때문에 반드시 생성
		System.out.println(name + "은(는) 하늘을 납니다.");
	}
}

public class C081_Abstract {
	public static void main(String[] args) {
	
//		Animal animal = new Animal("동물"); //미완성된 추상 메서드를 가질 수 있기 때문에 err
		//다형적 변수로 instance를 생성
		Animal a = new Human("사람");
		Animal b = new Tiger("호랑이");
		Animal c = new Eagle("독수리");
		
		a.alive();
		a.move();
		b.alive();
		b.move();
		c.alive();
		c.move();
		
	}
}
