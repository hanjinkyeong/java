package chapter.chapter11_Object;
/*
	[ record ]
	-java 16부터 정식 기능
	-데이터를 저장하기 위한 '간결한 클래스'
	-DTO(Data Transfer Object)를 만들 때 매우 편리
	
	특징
	1. 모든 필드는 자동으로 private final
	2. 모든 필드를 받는 생성자 자동 생성
	3. getter 자동 생성 (getname()이 아니라 name())
	4. equals(), hashCode(), toString() 자동 생성
	5. 불변 객체
	
	제한
	- 다른 클래스를 상속할 수 없음
	- abstract 선언 불가
	- interface 구현은 가능
 */

record Member(String name, int memberCode){

	//오버로딩 생성자
	public Member(int memberCode){
		this("이순신",memberCode);
	}
	//일반 메서드 정의 가능
	public void print(){
		System.out.println("회원: " + name);
	}
}

public class C98_Record {
	public static void main(String[] args) {
		Member member = new Member("홍길동",1234);
		
		//toString() 자동 생성
		System.out.println(member.toString());
		
		//getter 자동 생성
		System.out.println(member.name());
		System.out.println(member.memberCode());
		
		//setter 없음 (불변 객체)
	//	member.name() = "김철수";	 //err
	
		//오버로딩 생성자
		Member m2 = new Member(9999);
		System.out.println(m2);
		
		//메서드 호출
		m2.print();
		
	}
}
