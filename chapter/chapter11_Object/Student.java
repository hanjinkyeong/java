package chapter.chapter11_Object;

public class Student {
	String name;
	int stdNum;
	
	Student(){}
	
	Student(String name, int stdNum){
		this.name = name;
		this.stdNum = stdNum;
	}
	
	/*
		equals
		Object 클래스의 equals()는 기본적으로 주소값 비교를 함
		하지만 Student 객체의 경우 "학번이 같으면 같은 학생"으로
		판단하도록 equals를 재정의 한다.
	 */
	@Override
	public boolean equals(Object obj){
		//1. 같은 객체인지 확인 (주소값 비교)
		if (this==obj) return true;
		
		//2. null 체크
		if(obj ==null) return false;
		
		//3. 클래스 타입 확인
		if(getClass() != obj.getClass()) return false;
		
		//4. 형 변환
		Student other = (Student) obj;
		
		//5. 실제 데이터 비교(동일함 판단 기준)
		return this.stdNum == other.stdNum;
	}

	/*
		hashCode()
		hashCode는 객체를 빠르게 찾기 위한 정수값.
		equals가 true면 hashCode도 반드시 같아야 한다.
		
		여기서 학번을 기준으로 동일성을 판단하므로
		hashCode도 학번을 사용함.
	 */
	
	@Override
	public int hashCode(){
		return stdNum;
	}
	
	
	
	
}
