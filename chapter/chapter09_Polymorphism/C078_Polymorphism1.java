package chapter.chapter09_Polymorphism;

class Animal{
	void move(){
		System.out.println("동물이 움직입니다");
	}
}
class Human extends Animal{
	@Override
	void move(){
		System.out.println("사람이 두 발로 걷습니다.");
	}
}
class Tiger extends Animal{
	@Override
	void move (){
		System.out.println("호랑이가 네 발로 뜁니다.");
	}
}
class Eagle extends Animal{
	@Override
	void move(){
		System.out.println("독수리가 하늘을 납니다.");
	}
}

public class C078_Polymorphism1 {
	public static void main(String[] args) {
		Animal a = new Animal();
		Animal b = new Human();
		Animal c = new Tiger();
		Animal d = new Eagle();
		
		a.move();
		b.move(); //참조타입에 의해 재정의된것을 출력
		c.move();
		d.move();
		
		moveMethod(new Animal()); // Animal a = new Animal()
		moveMethod(new Human()); // Animal b = new Human()
		moveMethod(new Tiger()); //Animal c = new Tiger()
		moveMethod(new Eagle()); //Animal d = new Eagle()
		
	}
	public static void moveMethod(Animal animal){
		animal.move(); //Animal class 내 Human,Tiger,Eagle 다 있어서 한꺼번에 실행
	}
//	public static void moveMethod(Human human){
//		human.move();
//	}
//	public static void moveMethod(Tiger tiger){
//		tiger.move();
//	}
//	public static void moveMethod(Eagle eagle){
//		eagle.move();
//	}
}
