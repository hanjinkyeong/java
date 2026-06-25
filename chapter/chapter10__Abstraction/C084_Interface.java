package chapter.chapter10__Abstraction;
/*
	[ 인터페이스 ]
	인터페이스는 클래스가 구현해야 하는 기능의 규칙(설계도) 이다.
	
	특징
	1. 객체를 직접 생성할 수 없다.
	2. implements 키워드로 구현한다.
	3. 인터페이스 변수는 자동으로 public static final 상수가 된다.
	4. 인터페이스 메서드는 자동으로 public abstract 메서드가 된다.
	5. java 8버전 이상부터 default 메서드와 static 메서드를 사용할 수 있다. (구현부 존재)
	6. 인터페이스 타입으로 다형성을 표현할 수 있다. (타입 상속)
 */

interface Calc {
	//인터페이스 변수는 상수
	double PI = 3.14;
	
	//추상 메서드
	int add(int a, int b);
	int subtract(int a, int b);
	
	//default 메서드
	default void description(){
		System.out.println("계산기 인터페이스입니다.");
	}
	
	//static 메서드
	static int total(int arr[]){
		int sum =0;
		for (int n : arr){
			sum +=n;
		}
		return sum;
	}
}

class BasicCalc implements Calc {//추상메서드를 오버라이드로 구체화하지 않았기때문에
	
	@Override
	public int add(int a, int b) {
		return a+b;
	}
	
	@Override
	public int subtract(int a, int b) {
		return a-b;
	}
}


public class C084_Interface {
	public static void main(String[] args) {
		
		Calc calc = new BasicCalc();
		System.out.println(Calc.PI); //인터페이스 이름으로 출력 (PI는 static)
//		Calc.PI = 10.13; //err
		System.out.println(calc.add(10,5));
		System.out.println(calc.subtract(10,5));
		
		calc.description(); //default 메서드
		
		int[] arr= {1,2,3,4,5};
		System.out.println(Calc.total(arr));
		
	}
}
