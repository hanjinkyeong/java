package practice.practice.한진경;

import java.util.Scanner;

/**메서드 이름: sumRange
 *매개변수: int a, int b
 *반환값: int
 * sumRange(3,7) → 25
 * sumRange(7,3) → 25
 * a가 클 수도 있음
 * for문 써야됨
 * return 꼭 있어야됨*/

public class method_1 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int a, b;
		System.out.print("매개변수 : ");
		a = scan.nextInt();
		System.out.print(",");
		b = scan.nextInt();
		int c = 0;
		if(a>b) {
			c = b;
			b = a;
			a = c;}
		System.out.println("반환값: " + sumRange(a,b));
	}
	
	private static int sumRange(int a, int b) {
		int sum =0;
		for (int i = a; i <= b; i++) {
		sum += i;
		}
		return sum;
	}
	
}
