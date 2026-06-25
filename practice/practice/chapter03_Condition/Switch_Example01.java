package practice.practice.chapter03_Condition;

import java.util.Scanner;

public class Switch_Example01 {
	/*
	출생연도를 입력받아 띠를 출력하세요.
	연도를 12로 나눈 나머지에 따라 띠가 결정됩니다.
	
	0: 원숭이	6:호랑이
	1: 닭		7:토끼
	2: 개		8:용
	3: 돼지		9:뱀
	4: 쥐		10:말
	5: 소		11:양
	
	실행 예
	연도를 입력하세요 : 2001
	2001년생은 뱀띠입니다.
	 */
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		/* System.out.print("연도를 입력하세요. : ");
		int since = scan.nextInt();
		
		int ddi = since % 12;
		
		switch (ddi) {
			case 0:
				System.out.println(since + "년생은 원숭이띠 입니다.");
				break;
			case 1:
				System.out.println(since + "년생은 닭띠 입니다.");
				break;
			case 2:
				System.out.println(since + "년생은 개띠 입니다.");
				break;
			case 3:
				System.out.println(since + "년생은 돼지띠 입니다.");
				break;
			case 4:
				System.out.println(since + "년생은 쥐띠 입니다.");
				break;
			case 5:
				System.out.println(since + "년생은 소띠 입니다.");
				break;
			case 6:
				System.out.println(since + "년생은 호랑이띠 입니다.");
				break;
			case 7:
				System.out.println(since + "년생은 토끼띠 입니다.");
				break;
			case 8:
				System.out.println(since + "년생은 용띠 입니다.");
				break;
			case 9:
				System.out.println(since + "년생은 뱀띠 입니다.");
				break;
			case 10:
				System.out.println(since + "년생은 말띠 입니다.");
				break;
			default:
				System.out.println(since + "년생은 양띠 입니다.");
				break;
		}
		*/
		System.out.print("연도를 입력하세요 : ");
		int year = scan.nextInt();
		
		String result = "";
		switch (year%12) {
			case 0: result="원숭이"; break;
			case 1: result="닭"; break;
			case 2: result="개"; break;
			case 3: result="돼지"; break;
			case 4: result="쥐"; break;
			case 5: result="소"; break;
			case 6: result="호랑이"; break;
			case 7: result="토끼"; break;
			case 8: result="용"; break;
			case 9: result="뱀"; break;
			case 10: result="말"; break;
			case 11: result="양"; break;
		}
		System.out.println(year + "년생은 "+result+"띠 입니다.");
		
	}
}
