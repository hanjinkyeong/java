package chapter.chapter12_Generic;
/*
	[ 제네릭 ]
	1. 정의
	데이터 타입에 의존하지 않고, 클래스나 메서드에서 사용할 타입을
	외부에서 지정할 수 있도록 하는 기능
	
	즉, 특정(Specific) 타입을 미리 고정하지 않고
	사용할 때 타입을 결저앟는 일반(Generic) 타입 구조이다.
	
	2. 목적
	- 타입 안정성 확보(컴파일 시점에 오류 방지)
	- 코드 재사용성 증가, 유지보수성 향상
 */

class Coffee{
	@Override
	public String toString() {return "커피";} //toString은 Object꺼기 때문에 Override가 가능함
}

class Juice{
	@Override
	public String toString() {return "쥬스";}
}

//Object 방식
class BeverageBox{
	private Object beverage;
	
	public BeverageBox(Object beverage){
		this.beverage = beverage;
	}
	public Object getBeverage(){
		return beverage;
	}
}

//Generic 방식
class GenericBox<T>{
	private T beverage;
	
	public GenericBox(T beverage){
		this.beverage = beverage;
	}
	
	public T getBeverage(){
		return beverage;
	}
	
}


public class C099_Generic1 {
	public static void main(String[] args) {
		//1. Object 사용 (모든 타입 가능)
		BeverageBox box1 = new BeverageBox(new Coffee());
		
		// 강제 형 변환 필요 (꺼낼 떄 불편, 타입 안정성X)
		Coffee coffee1 = (Coffee) box1.getBeverage();
		System.out.println("Object 방식: " + coffee1);
	
		//잘못된 형 변환도 컴파일은 되버림
//		Juice juice1 = (Juice) box1.getBeverage();
		
		//2. Generic 사용
		GenericBox<Coffee> box2 = new GenericBox<>(new Coffee()); //제네릭 안에 있는 T는 다 Coffee로 바뀐다
		
		Coffee coffee2 = box2.getBeverage();
		System.out.println("Generic 방식: " + coffee2);
		
//		Juice juice2 = box2.getBeverage(); //err 커피로 이미 바꼈는데 주스를 담으려고 하니
	}
	
	
}
