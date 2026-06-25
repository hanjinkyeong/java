package chapter.chapter06_Class;

/*
	초기화 블록
	1. static 초기화 블록
		- 클래스가 처음 로딩될 때 한번만 실행
	2. instance 초기화 블록
		- 객체가 생성될 때마다 실행
		- 생성자보다 먼저 실행
 */
class ScitCenter{
	//기본값: int, double=0, boolean=false, 참조형=null
	static int num = 1000;
	int num2 = 110000;
	
	//클래스(=정적) 변수
	//클래스 변수 초기화 순서: 기본값->명시적초기화->클래스 초기화 블럭
	static int totalClass; //개설된 총 기수
	static String courseName; //과정명
	
	//인스턴스 변수
	//초기화 순서: 기본값-> 명시적초기화-> 인스턴스 초기화 블럭-> 생성자
	int classNumber;	//기수 번호
	
	//static 초기화 블록
	static {
		courseName = "SCIT MASTER";
		System.out.println("교육과정 초기화 완료");
//		classNumber = 100; //err ->static이 붙지 않은 변수는 불러올 수 없다
	} //static은 맨 처음 한번만 불러옴
	
	//instance 초기화 블록
	{
		totalClass++;
		classNumber = 11 + totalClass; //static 붙지않아도 선언 가능
		System.out.println("신규 기수 개설 준비");
	}
	
	ScitCenter(){
		System.out.println(classNumber + "기 과정 개설 완료");
	}
	
}



public class C050_Constructor4 {
	public static void main(String[] args) {
	ScitCenter c1 = new ScitCenter();
	ScitCenter c2 = new ScitCenter();
	ScitCenter c3 = new ScitCenter();
	System.out.println();
	
	System.out.println("c1 기수: " + c1.classNumber + "기");
	System.out.println("c2 기수: " + c2.classNumber + "기");
	System.out.println("c3 기수: " + c3.classNumber + "기");
	
	System.out.println("총 개설된 기수: " + ScitCenter.totalClass);
	System.out.println("과정명: " + ScitCenter.courseName); //instance를 만들지않아도 static이기 때문에 선언이 가능함(클래스.선언)
	
	System.out.println(c1.totalClass);
	System.out.println(ScitCenter.totalClass);
	ScitCenter c4 = new ScitCenter();
	System.out.println(ScitCenter.totalClass);
	System.out.println(c2.totalClass);
	}
}
