package chapter.chapter08_Inheritance;
/*
	[ final ]
	1. final이 붙은 변수
		값 변경 불가(상수)
	2. final이 붙은 메서드
		자식 클래스에서 오버라이딩 불가
	3. final이 붙은 클래스
		상속 불가
 */
final class FinalVehicle{
	void info(){
		System.out.println("final 클래스");
	}
}

//class Truck extends FinalVehicle{} //err (상속불가)

class Vehicle{
	final int MAX_SPEED = 120;
	
	final void move(){
		System.out.println("vehicle 이동");
	}
}
class Car extends Vehicle{
	void drive(){
		System.out.println("Car 운전");
	}

//	@Override
//	void move(){
//		System.out.println("재정의");
//	}
}
public class C074_Final {
	public static void main(String[] args) {
	Car c = new Car();
		System.out.println("MAX_SPEED: " + c.MAX_SPEED);
		
		c.move();
		c.drive();
		
//		c.MAX_SPEED = 200; //err(값 변경 불가)
	
	}
}
