package chapter.chapter13_Collection;

import java.util.Set;
import java.util.TreeSet;

/*
	[ Comparable ]
	-객체를 비교하여 정렬 기준을 정의하는 인터페이스
	-클래스 내부에서 정렬 기준을 정의
	-TreeSet, TreeMap에서 정렬을 위해 사용된다
	
	메서드
	compareTo(T o)
	
	반환값 의미
	양수:	현재 객체 > 비교 객체
	0:		같은 객체(중복으로 판단)
	음수:	현재 객체 < 비교 객체
 */
class Member implements Comparable<Member>{
	
	String name;
	int age;
	
	public Member(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	@Override
	public String toString(){
		return name + "(" + age + ")";
	}
	
	@Override
	public int compareTo(Member m) {
		//1차 정렬: 이름(오름차순)
//		int result = this.name.compareTo(m.name);//가나다 순
		int result = this.name.compareTo(m.name)*-1; //역순
		
		//이름이 같으면 나이로 정렬
		if(result==0){
			return this.age - m.age;
		}
		
		return result;
	}
}
public class C117_Comparable {
	public static void main(String[] args) {
		Set<Member> set = new TreeSet<>(); //동일하면 저장이 안됨
		set.add(new Member("홍길동",20));//이걸로 출력
		set.add(new Member("강감찬",50));
		set.add(new Member("이순신",35));
		set.add(new Member("홍길동",25));//출력안됨
		
		for(Member m : set){
			System.out.println(m);
		}
	}


}
