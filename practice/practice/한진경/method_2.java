package practice.practice.한진경;

import java.util.Scanner;

/**
 * 메서드 이름: isEven
 * 매개변수: int num
 * 반환값: boolean
 * isEven(4) → true
 * isEven(7) → false
 */
public class method_2 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("매개변수: ");
		int num = scan.nextInt();
		System.out.println(isEven(num));
	}
	public static boolean isEven(int num){
		return num % 2 == 0;
	}
}
