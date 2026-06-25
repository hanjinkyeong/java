package practice.practice.한진경;

import java.util.Scanner;

/**
 * 메서드 이름: sumEven
 * 매개변수: int[] arr
 * 반환값: int
 * arraySum() → 전체 합
 * isEven() → 짝수 판단
 * for문 돌린다
 * → arr[i] 하나씩 꺼낸다
 * → 짝수면 더한다
 */
public class Method_4 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("매개변수 저장길이: ");
		int a = scan.nextInt();
		int[] arr = new int[a];
		for (int i = 0; i <arr.length ; i++) {
			System.out.print("매개변수 "+(i+1)+"번 : ");
			int b = scan.nextInt();
			arr[i] = b;
		}
		arraySum(arr);
		System.out.println("매개변수 짝수들의 합: " + arraySum(arr));
		
	}
	
	public static boolean isEven(int num){
		return num % 2 == 0;
	}
	
	public static int arraySum(int[] arr){
		int sum = 0;
		
		for (int i = 0; i < arr.length; i++){
			if(isEven(arr[i])){   // 여기 핵심
				sum += arr[i];
			}
		}
		
		return sum;
	}
}

