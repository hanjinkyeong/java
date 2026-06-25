package chapter.chapter03_Condition;

import java.util.Scanner;

public class C027_SwitchExpression
{
	public static void main(String[] args) {
/*		 [Switch expression]
		-java 14 이상 지원
		-Switch문이 "값을 반환" 할 수 있는 형태 지원
		-"->" 문법을 사용하므로 break 필요 없음
		-여러 줄의 작업 후 값을 반환할 떄는 yield 사용
		-default를 작성하는 것이 안전
*/
		int ranking = 1;
		String medal = switch (ranking){
			case 1 -> {
				System.out.println("우승을 축하합니다.");
				yield "금메달"; //중괄호를 사용했을 떄 앞에 yield 붙여줌 / switch case문에만 나옴
			}
			case 2 -> "은메달"; //한줄은 중괄호를 사용하지 않아도 됨
			case 3 -> "동메달";
			case 4,5 -> "장려상";
			default -> "참가상"; //반드시 default를 사용해야한다 (안쓰면 오류 남)
		};
		System.out.println(medal + "을 수여합니다.");
		
		
		Scanner scan = new Scanner(System.in);
		System.out.print("몇 등? : ");
		int ranking2 = scan.nextInt();
		String medal2 = switch (ranking2){
			case 1 -> {
				System.out.println("우승을 축하합니다.");
				yield "금메달";
			}
			case 2,3 -> "은메달";
			case 4,5 -> "동메달";
			default -> "참가상";
			
		};
		System.out.println(medal2 + "을 수여합니다.");
		
		//값을 반환하지 않는 switch
		switch (2){
			case 1 -> System.out.println("안녕1");
			case 2 -> System.out.println("안녕2");
			case 3 -> System.out.println("안녕3");
			default -> System.out.println("기타");
		}
		
		
		
		
		
	}
}
