package chapter.chapter13_Collection;

import java.util.HashMap;

/*
	
 */
class Human {
	int age;
	String name;
	
	public Human(int age, String name) {
		this.age = age;
		this.name = name;
	}
	
	@Override
	public boolean equals(Object obj){
		if(obj instanceof Human){
			Human other = (Human) obj;
			return age == other.age && name.equals(other.name);
		}else {
			return false;
		}
	}
	@Override
	public int hashCode(){
		return name.length() + age;
	}
}

public class C115_HashMap2 {
	public static void main(String[] args) {
		
		HashMap<Human,Integer> donate = new HashMap<>();
		donate.put(new Human(42,"김기남"),10000);
		donate.put(new Human(24,"박수빈"),20000);
		donate.put(new Human(20,"박수현"),5000);
		donate.put(new Human(11,"최상미"),8000);
		
		Human park = new Human(20,"박수현");
		System.out.println(park.name+"씨의 기부금: " + donate.get(park)); //기부금 null -> 주소값이 다른 instance라서
		//재정의해주면 뜸 (@Override)
	}
}
