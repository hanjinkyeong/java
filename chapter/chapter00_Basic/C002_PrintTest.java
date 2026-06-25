package chapter.chapter00_Basic;


//클래스
public class C002_PrintTest {
	
	//메서드
	public static void main(String[] args) {
		
		//실행할 코드 작성
		
		//출력을 도와주는 메서드
		
		System.out.println("안녕하세요.");
		System.out.println(123);
		System.out.println(132);
		//실행 단축키 : ctrl + shift + F10
		//syso=sout
		
		//1.문자(char)
		System.out.println('가'); //한 글자만 가능 , 싱글쿼터
		
		//2.문자열(string)
		System.out.println("안녕하세요"); //여러개 쓰려면 더블쿼터
		
		//3.숫자
		System.out.println(1000);
		System.out.println(3.14);
		
		//4.문자열 연결
		System.out.println("나이: "+ 20);
		System.out.println("name: "+ "홍길동");
		
		//5. 연산 출력
		System.out.println(10+20);
		System.out.println("10+20 = "+(10+20));
		System.out.println("10+20 = "+10+20 ); //계산식은 소괄호 사용해야함 안하면 숫자 이어작성만 됨
		
	}
}
