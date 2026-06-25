package practice.practice.한진경;

import java.util.Scanner;

/**
 * 메서드 이름: arraySum
 * 매개변수: int[] arr
 * 반환값: int
 * int[] arr = {1,2,3,4};
 * → 결과: 10
 * for문 써라 (이건 무조건)
 */

public class method_3 {
	public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	int[] arr = new int[4];
		for (int i = 0; i < 4; i++) {
			System.out.print("매개변수" + (i+1) + " : ");
			int a = scan.nextInt();
			arr[i] = a;
		}
		
		System.out.println("반환값: " + arraySum(arr));
		
	}
	public static int arraySum(int[] arr){
		int sum = 0;
		
		for (int i = 0; i < arr.length; i++){
			sum += arr[i];
		}
		
		return sum;
	}
	
}
