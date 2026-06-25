package chapter.chapter13_Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/*
	[Comparator]
	-외부에서 객체의 정렬 기준을 정의하는 인터페이스
	-compare(T o1, T o2) 메서드를 구현
	
	Comparable: 클래스 내부 정렬 기준
	Comparator: 외부 정렬 기준
 */
class Person{
	String name;
	int age;
	
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	@Override
	public String toString() {
		return name + "(" + age + ")";
	}
}
//외부에 만듬
//Person 인스턴스의 이름 기준 정렬객체
class PersonNameComparator implements Comparator<Person>{
	@Override
	public int compare(Person p1, Person p2){
		return p1.name.compareTo(p2.name);
	}
}

@FunctionalInterface
interface MyPrinter{
	void print();
	
}

public class C118_Comparator {
	public static void main(String[] args) {
		
		List<Person> list = new ArrayList<>();
		list.add(new Person("홍길동",30));
		list.add(new Person("강감찬",80));
		list.add(new Person("이순신",45));
		
		System.out.println("===1. 일반 클래스 방식===");
//		Collections.sort(list); //err -> 크고 작음을 무슨 기준으로 정렬하겠느냐
		Collections.sort(list,new PersonNameComparator()); //정렬할 수 있는 기준을 주면 됨 (외부로부터 만들자)
		printList(list);//출력
		
		System.out.println("===2. 익명 클래스 방식===");
		Collections.sort(list, new Comparator<Person>() {
			@Override
			public int compare(Person o1, Person o2) {
				return o1.name.compareTo(o2.name);
			}
		});
		printList(list);
		
		System.out.println("===3. 람다식 방식===");
		Collections.sort(list,(p1,p2)->p1.name.compareTo(p2.name));
		printList(list);
		
		System.out.println("===4. 심화 ===");
		//1. 익명 클래스 방식
		MyPrinter p1 = new MyPrinter() {
			@Override
			public void print() { //print구문 사용을 위해 이름이 없는 클래스를 사용
				System.out.println("안녕하세요.");
			}
		};
		p1.print();
		
		//2. 람다식 방식 (시험에는 정렬까지만 나오고 이거 안나옴)
		MyPrinter p2 = () -> System.out.println("반갑습니다.");
		p2.print(); //인터페이스가 여러개인 구문은 람다로 표현 못함
	}
	static void printList(List<Person> list){//반복문 여러번 출력하기 위한 메소드
		for(Person p : list){
			System.out.println(p);
		}
	}
	
}
