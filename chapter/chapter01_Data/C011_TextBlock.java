package chapter.chapter01_Data;

public class C011_TextBlock {
	public static void main(String[] args) {
		
		/* 텍스트 블록 (Text Block)
		java15버전 위로만 지원됨
		"""로 여러 줄 문자열을 작성
		
		특징
		1. 여러 줄 문자열을 쉽게 작성
		2. 자동 줄바꿈 처리
		3. 따옴표 등 escape 필요없음
		4. HTML/JSON/SQL 작성에 매우 편리
		 */
		
		//텍스트 블록 방식
		String textBlock = """
				이름: "한진경"
				나이: 30
				직업: 프로그래머
				""";
		System.out.println(textBlock);
		
		// SQL 작성 예시
		String sql = """
				SELECT *
				FROM users
				WHERE age > 20
				ORDER BY name
				""";   // 선택된 유저들 중 20세 이상을 찾아서 이름순으로 정렬해달라는 내용
		System.out.println(sql);
		
		// formatted() - 문자열 포매팅 기능
		String name = "홍길동";
		int age = 30;
		
		//%s = 문자열 %d = 정수 를 채워넣을 수 있음 printf를 검색해보면 사용법 나옴
		String message = """
				이름: %s
				나이: %d
				""".formatted(name,age);
		System.out.println(message);
	}
}
