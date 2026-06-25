package chapter.chapter10__Abstraction;

abstract class Car {
	public abstract void drive();//추상 메서드
	public abstract void stop();
	
	private void startCar() {//접근제어라서 오버라이딩이 안된다
		System.out.println("시동을 켭니다."); //구현부
	}
	
	private void turnOff() {
		System.out.println("시동을 끕니다.");
	}
	
	//template 메서드 (메서드들의 흐름을 템플릿화 시키겠다)
	final public void run() { //final이 붙어서 오버라이딩이 금지
		startCar(); //구현부가 존재하는 메서드
		drive();
		stop();
		turnOff();
	}
}
class AICar extends Car{//메서드 재정의를 해주어야 err가 꺼짐
	@Override
	public void drive() {
		System.out.println("자율 주행합니다.");
		System.out.println("자동차가 알아서 방향을 전환합니다.");
	}
	
	@Override
	public void stop() {
		System.out.println("스스로 멈춥니다.");
	}
}

class ManualCar extends Car{
	@Override
	public void drive() {
		System.out.println("사람이 운전합니다.");
		System.out.println("사람이 핸들을 조작합니다.");
	}
	
	@Override
	public void stop() {
		System.out.println("브레이크로 정지합니다.");
	}
}
	


public class C082_TemplateMethod {
	public static void main(String[] args) {
		//추상클래스를 이용한 템플릿 메서드
		System.out.println("=== 자율 주행하는 자동차 ===");
		Car myCar = new AICar();
		myCar.run();
		
		System.out.println("=== 사람이 운전하는 자동차 ===");
		Car hisCar = new ManualCar();
		hisCar.run();
	}
	
	
	
	
}
