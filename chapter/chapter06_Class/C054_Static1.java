package chapter.chapter06_Class;
/*
	[static 변수]
	1. static 변수 (=클래스 변수, 정적 변수)
	 - 모든 객체가 공유
	 - 객체의 생성없이 클래스 이름으로 사용 가능
	2. instance 변수
	 - 객체마다 따로 생성됨
	 - 객체를 생성해야 사용이 가능
 */
class School{ //클래스에는 변수와 메서드만 생성가능
	//static 변수
	static String schoolName = "부산고등학교";
	
	//instance 변수
	String studentName;
	
	//생성자(우클릭 생성으로 만들기)
	public School(String studentName) {
		this.studentName = studentName;
	}
	
	// instance 메서드
	void printInfo(){
		System.out.println("학교 이름: " + schoolName);
		System.out.println("학생 이름: " + studentName);
	}
}
public class C054_Static1 {
	public static void main(String[] args) {
		School s1 = new School("홍길동");
		School s2 = new School("김철수");
		
		s1.printInfo();
		System.out.println();
		s2.printInfo();
		System.out.println("==========");
		System.out.println("s1 학교명: " + s1.schoolName);
		System.out.println("s2 학교명: " + s2.schoolName);
		
		// 권장 방식
		System.out.println("클래스로 접근: " + School.schoolName);
		
		
	}
}
