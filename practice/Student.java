package practice;

public class Student extends person {//person으로부터 상속을 받는다
	//자식이 만들어지려면 부모가 먼저 만들어져야한다
	int stdNo;
	
	public Student(String name, int age, int stdNo) {
		super(name, age); //부모인 person 호출, 부모 클래스에 매개변수가 있기때문에
		this.stdNo = stdNo;
	}//공통된 속성과 기능을 재사용하기 위해
	
	@Override
	public void update(String name, int age) {
		this.setName(name);
		this.setAge(age);
	}
}






