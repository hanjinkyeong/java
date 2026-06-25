package practice.practice.chapter11_Object;

import java.util.Scanner;

public class Object_Example01 {
	
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
/*
		주민등록번호 입력받기
		1. - 을 포함한 14자리 문자열을 입력받는다.
		2. 14자리가 아니거나, 7번째 문자가 - 가 아니면 종료한다.
		3. 앞 6자리는 생년월일, 뒤 첫 번째 숫자는 성별/세기를 판별한다.
		4. 뒷자리 첫 숫자가
		   1, 2 -> 1900년대
		   3, 4 -> 2000년대
		   1, 3 -> 남성
		   2, 4 -> 여성
		   
		출력결과
			주민등록번호를 입력하세요 (예: 980101-1234567): 980101-1234567
			출생 연도 : 1998
			출생 월 : 01
			출생 일 : 01
			성별 : 남성
 */
		
		System.out.print("주민등록번호를 입력하세요 (예: 980101-1234567): ");
		String ssn = scan.nextLine();
		if (ssn.length() != 14 || ssn.charAt(6) == '-') return;
		
		String yy = ssn.substring(0, 2);
		String mm = ssn.substring(2, 4);
		String dd = ssn.substring(4, 6);
		
		char g = ssn.charAt(7);
		
		int century;
		String gender;
		if (g == '1' || g == '2') century = 1900;
		else if (g == '3' || g == '4') century = 2000;
		else return; // 문제 조건(1~4) 아니면 종료
		
		if (g == '1' || g == '3') gender = "남성";
		else gender = "여성"; // 2 또는 4
		
		int year = century + Integer.parseInt(yy);
		
		System.out.println("출생 연도 : " + year);
		System.out.println("출생 월 : " + mm);
		System.out.println("출생 일 : " + dd);
		System.out.println("성별 : " + gender);
	}
}