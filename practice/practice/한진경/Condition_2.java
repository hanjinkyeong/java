package practice.practice.한진경;

import java.util.Objects;
import java.util.Scanner;

/**
 * 학생의 점수를 기반으로 학점을 출력하는 자바 프로그램을 작성하자. 다음과 같은 기준을 따른다.
 *
 * 90점 이상: "A"
 * 80점 이상 90점 미만: "B"
 * 70점 이상 80점 미만: "C"
 * 60점 이상 70점 미만: "D"
 * 60점 미만: "F"
 *
 * 점수는 변수 (int score)로 지정하고, 해당 변수를 기반으로 학점을 출력하자.
 *
 * 출력 예시
 *
 * score: 95
 * 출력: 학점은 A입니다.
 *
 * score: 85
 * 출력: 학점은 B입니다.
 *
 * score: 75
 * 출력: 학점은 C입니다.
 *
 * score: 65
 * 출력: 학점은 D입니다.
  */

public class Condition_2 {
	static void main() {
		String score0; String score2;
		String grade = " ";
		String grade2 = " ";
		String exit = "play";
		Scanner scan = new Scanner(System.in);
		
		do{
			System.out.print("score1 : ");
			score0 = scan.next();
			int score1 = Integer.parseInt(score0);
			System.out.print("score2 : ");
			score2 = scan.next();
			int score3 = Integer.parseInt(score2);
			if (score1 <= 100) {
				if (score1 >= 90) {
					grade = "A";
				} else if (score1 >= 80) {
					grade = "B";
				} else if (score1 >= 70) {
					grade = "C";
				} else if (score1 >= 60) {
					grade = "D";
				} else grade = "F";}
			else
				System.out.println("잘못 입력하셨습니다.");
			if (score3 <= 100){
				if (score3 >= 90) {
					grade2 = "A";
				} else if (score3 >= 80) {
					grade2 = "B";
				} else if (score3 >= 70) {
					grade2 = "C";
				} else if (score3 >= 60) {
					grade2 = "D";
				} else grade2 = "F";}
			else
				System.out.println("잘못 입력하셨습니다.");
		
			System.out.println("출력: score1 학점은 " + grade + "입니다.");
			System.out.println("출력: score2 학점은 " + grade2 + "입니다.");
			System.out.print("다시하시려면 'play' + enter 입력, ");
			System.out.print("종료하시려면 'exit' 입력 : ");
			exit = scan.next();
		}while(!Objects.equals(exit, "exit"));
		
	}
}
