package practice.practice.한진경;

import java.util.Scanner;

public class Method_3_1 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.print("숫자 입력 (예: 1,2,3,4): ");
		String input = scan.nextLine();

		// 문자열 → 배열로 쪼개기
		String[] temp = input.split(",");

		// int 배열 생성
		int[] arr = new int[temp.length];

		// 문자열 → 숫자로 변환
		for (int i = 0; i < temp.length; i++) {
			arr[i] = Integer.parseInt(temp[i].trim()); //공백 같이 입력받으면 터지니까 안전하게
		}
	}
}
