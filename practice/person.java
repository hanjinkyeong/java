package practice;

import java.util.*;

public abstract class person {
	private String name;
	private int age;
	
	public person(){
	}
	public person(String name){
		this.name=name;
	}
	public person(int age){
		this.age=age;
	}
	public person (String name, int age){
		this(age);
		this.name=name;
	}
	
	public int getAge() {
		return age;
	}
	
	public void setAge(int age) {
		if(age<0||age>100){
			System.out.println("나이 정보가 잘못됐습니다.");
			return;
		}
		this.age=age;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	//toString 재정의
	@Override
	public String toString(){
		return """
				이름: %s, 나이: %d
				""".formatted(this.name,this.age);
	}
	
	//equals(비교) & hashcode -- 생성으로 만들 수 있다
	@Override //자기 자신과 학생끼리 비교가 가능 --> p1.equals(p2)
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;
		person person = (person) o;
		return age == person.age && Objects.equals(name, person.name);
	}
	
	@Override //학생의 이름과 나이가 같으면 같다고 한다
	public int hashCode() {
		return Objects.hash(name, age);
	}
	
	public abstract void update(String name, int age);
	/*
	hashCode() = 몇 번 서랍에 넣을지 결정
	equals() = 서랍 안에서 같은 학생인지 최종 확인
	*/
	
	public abstract class Person{ //추상메서드를 포함하고 있는 클래스를 추상클래스
		public abstract void update(String name, int age);// {바디}가 없는 메소드를 추상메소드라고 한다
		//구체적인 구현부는 없지만 목적을 안내 (어떻게 할지는 자식 클래스에서 지정)
	}
	
	
	public static void main(String[] args) {
	/*	person p1 = new person();
		person p2 = new person("홍길동",20);
		System.out.println("이름: " + p1.name + " 나이: " + p1.age);
		System.out.println("이름: " + p2.name + " 나이: " + p2.age);
		p1.setName("한진경");
		p1.setAge(30);
		System.out.println("이름: " + p1.name + " 나이: " + p1.age);
		System.out.println(p1);//toString으로 재정의한 구문으로 p1나옴
		System.out.println(p2);//재정의 p2
		
		System.out.println(p1.equals(p2));//p1은 p2와 같은가를 비교함
		//(p1==p2) 이렇게 적으면 안된다
		
		Student student = new Student("한신",22);
		System.out.println(student);
*/
		person student = new Student("한진경",30,1);
		person teacher = new Teacher("김도건",27,"기계공학과");
		System.out.println(student);
		student.update("한은진",29);
		teacher.update("한신",22);
		
		//배열: 동일할 타입의 데이터의 집합
		Student[] students = new Student[3];
		Teacher[] teachers = new Teacher[3];
		person[] persons = new person[3];
		persons[0] = student;
		persons[1] = teacher;
	//	students[0] = teacher; 는 안됨
		
		//컬렉션 프레임워크
		// 1. list : 순서가 있고 중복을 허용한다
		List<person> list = new ArrayList<>();
		list.add(student);
		System.out.println(list.get(0)); // index 0번 조회
		System.out.println(list.get(1));
		for(person p : list){
			System.out.println(p); // 전체 출력
		}
		//	list.remove(student); -- 객체 삭제
		//	list.remove(0); -- index 0번 삭제
		
		// 2. map : key-value 구조로 데이터를 저장하고 키는 중복 안됨, 값은 중복 가능
		//Map<String,person> map = new HashMap<>();
		Map<Integer,person> map = new HashMap<>();
		map.put(10,student);
		map.put(2,teacher);
		
		System.out.println(map.get(10));
		System.out.println(map.get(2));
		
	//	map.remove(10);
	//  map.remove(teacher);
		
		// 3. set : 순서가 없는것은 아니지만 보장되지 않고 중복이 안된다
	
	/* 1. 나이순 정렬
	 list.sort((p1, p2) -> p1.getAge() - p2.getAge());

	for(person p : list){
    	System.out.println(p);
		}
		
		2. 이름순 정렬
		list.sort((p1, p2) -> p1.getName().compareTo(p2.getName()));

		for(person p : list){
    		System.out.println(p);
		}
		
		3. Collections.sort 사용
		Collections.sort(list,
        (p1, p2) -> p1.getAge() - p2.getAge());
        
        4.Comparator 사용 (가장 깔끔)
        list.sort(Comparator.comparing(person::getAge));
        list.sort(Comparator.comparing(person::getName));
		 */
	}
	
}