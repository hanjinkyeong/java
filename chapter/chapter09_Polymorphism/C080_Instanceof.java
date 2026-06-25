package chapter.chapter09_Polymorphism;
/*
		[instanceof 연산자]
		참조변수가 특정 타입의 인스턴스를 참조하고 있는지 확인하는 연산자
		
		형식
			참조변수 instanceof 클래스명
			
		결과
			true: 해당 타입의 인스턴스이거나, 그 자식 타입의 인스턴스인 경우
			false: 해당 타입이 아닌 경우
 */
class Dog extends Animal{
	void bark(){
		System.out.println("멍멍");
	}
}
class Dove extends Animal{
	void fly(){
		System.out.println("퍼득 퍼득");
	}
}

public class C080_Instanceof {
	public static void main(String[] args) {
		//1. 자신의 타입으로 객체 생성
		Dog dog1 = new Dog();
		dog1.move();
		dog1.bark();
		System.out.println();
		
		//2. 부보 타입으로 업캐스팅
		Animal dog2 = new Dog();
//		dog2.bark(); //err - 부모꺼는 내꺼 내껀 내꺼이기에 부모 메소드로 생성했기 때문에 자식걸로는 표현 안됨
		
		//3. 다른 자식 객체도 부모 타입으로 참조 가능
		Animal dove = new Dove();
		dove.move();
//		dove.fly(); //err
		
		//4. 순수 부모 객체
		Animal animal = new Animal();
		animal.move();
		
		testAnimal(dog1);
		testAnimal(dog2);
		testAnimal(dove);
		testAnimal(animal);
		
		System.out.println("=== instanceof 결과 확인=== ");
		System.out.println("dog1 instanceof Animal: " + (dog1 instanceof Animal));
		System.out.println("dog2 instanceof Animal: " + (dog2 instanceof Animal));
		System.out.println("dog2 instanceof Dog: " + (dog2 instanceof Dog));
		System.out.println("dove instanceof Animal: " + (dove instanceof Animal));
		System.out.println("dove instanceof Dove: " + (dove instanceof Dove));
		System.out.println("animal instanceof Dog: " + (animal instanceof Dog));
		System.out.println("animal instanceof Dove: " + (animal instanceof Dove));
	}
	static void testAnimal(Animal animal){
		System.out.println("[testAnimal] 실행");
		animal.move();
//		Dog mydog = (Dog) animal; //강제형변환
//		mydog.bark(); //에러가 뜸
		
		if (animal instanceof Dog){ //안전하게 형변환
			Dog mydog = (Dog) animal;
			mydog.bark();
		}
		//패턴 매칭
		else if (animal instanceof Dove ) {//(animal instanceof Dove myDove)
			Dove myDove = (Dove) animal; //위에가 이거까지 포함된 내용임
			myDove.fly();
		}else{
			System.out.println("Animal 입니다.");
		}
		
	}
	
}
