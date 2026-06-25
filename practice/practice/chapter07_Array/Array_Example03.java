package practice.practice.chapter07_Array;

import java.util.Scanner;

public class Array_Example03 {
	public static void main(String[] args) {
/*
		Original : 10 20 30 40 50 60 70 80 90 100
		변경하고 싶은 위치1을 입력하세요
		1
		변경하고 싶은 위치2를 입력하세요
		10
		New : 100 20 30 40 50 60 70 80 90 10
*/
		Scanner scan = new Scanner(System.in);
		int[] num = {10,20,30,40,50,60,70,80,90,100};
		for (int i = 0; i < num.length; i++) {
			System.out.print(num[i] + " ");
		}
		System.out.println();
		
		System.out.println("변경하고 싶은 위치1을 입력하세요");
		int a = scan.nextInt()-1;
		System.out.println("변경하고 싶은 위치2을 입력하세요");
		int b = scan.nextInt()-1;
		int[] num2 = new int[10];
		System.arraycopy(num,a,num2,0,1);
		System.arraycopy(num,b,num,a,1);//(복사할 배열, 복사할 첫 위치, 대상 배열, 붙여넣을 첫 위치, 복사할 요소 개수)
		System.arraycopy(num2,0,num,b,1);
		/* 선생님 풀이 (로직대로)
		int num2 = num[a-1];
		num[a-1] = num[b-1];
		num[b-1] = num2;
		*/
		System.out.print("new: ");
		for (int i = 0; i < num.length; i++) {
			System.out.print(num[i] + " ");
		}
		
		/* 두 배열을 변경하는 로직
		int temp;
		temp = arr[before-1];
		arr[before-1]=arr[after-1];
		arr[after-1]=temp;
		so("new: ");
		for(int i =0; i<arr.length;i++){
		so(arr[i]+" ");
		}
		 */
	}
}
