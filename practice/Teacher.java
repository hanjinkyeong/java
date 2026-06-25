package practice;

public class Teacher extends person{
	String major;
	
	public Teacher(String name, int age, String major){
		super(name, age);
		this.major = major;
	}
	
	//부모의 메서드를 자식 클래스 내에서 재정의하는것을 오버라이드
	@Override
	public void update(String name, int age){
		this.setName(name);
		this.setAge(age);
	}
	
	//메서드의 오버로드(동일 네임의 메서드를 정의) -확장성과 유지보수가 쉬워진다
	public void update(String name, int age, String major){
		this.setName(name);
		this.setAge(age);
		this.major = major;
	}
	
}
