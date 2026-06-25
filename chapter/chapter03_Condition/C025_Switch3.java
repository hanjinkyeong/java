package chapter.chapter03_Condition;

public class C025_Switch3 {
	public static void main(String[] args) {
		
		//switch문에서 String 사용
		String country = "China";
		
		switch (country){
			case "Korea" :
				System.out.println("Seoul");
				break;
			case "China" :
				System.out.println("Beijing");
				break;
			case "Japan" :
				System.out.println("Tokyo");
				break;
			default:
				System.out.println("해당 국가의 수도 정보가 없습니다.");
				break;
		}
		
		// 2. String 비교
		// == : 참조(주소) 비교
		// equals() : 문자열 내용 비교
		
		String a = "안녕"; //참조형 데이터라서 "안녕" 문자열이 heap 내 '문자열상수풀' 영역에 들어가고 주소값이 생김
		String b = "안녕"; //a와 같은 주소값이 생김
		System.out.println("a==b : " + (a==b)); //같다 : true 가 나옴
		
		String c = new String("안녕"); //heap 내 일반영역에 주소값 생김
		System.out.println("a==c : " + (a==c)); //다르다 : false 가 나옴
		System.out.println("a.equals(c) : " + a.equals(c)); // a라는 문자열과 비교 (참조주소값 동일여부가 아닌 문자 일치하는지 비교)
		
		
		
		
	}
}
