package chapter.chapter03_Condition;

public class C021_IF2 {
	public static void main(String[] args) {
		// 1. if block
		int age = 15;
		
		if (age>=19){
			System.out.println("성인입니다.");
			System.out.println("술집 입장.");
		}
		
		// 2. 중괄호가 없는 if
		//if문은 바로 다음 한 줄만 제어
		
		if (age>=19)
			System.out.println("성인입니다.");
			System.out.println("술집 입장."); //2번 째 줄이라서 출력됨
		
		
	}
}
