package chapter.chapter07_Array;
/*//1
int[] a = new int[10]; //배열 선언
//2
int[] a1 = new int[] {0,1,2,3,4,5}; //배열 선언, 초기화
//{} 안에 있는것 = 배열명 (인덱스 연산자)
//3
int[] a2;
a2 = new int[]{6,7,8}; //먼저 선언하면 new int[]를 생략할 수 없다*/


/*
	[배열]
	-같은 타입의 데이터를 하나의 변수로 여러 개 저장할 수 있는 자료 구조
 */
public class C058_Array1 {
	public static void main(String[] args) {
		//1. 배열 선언 + 생성
		int[] arr1; //배열 선언
		arr1 = new int[5]; //배열 생성
		
		System.out.println("arr1[0] = " + arr1[0]);
		System.out.println("arr1[1] = " + arr1[1]);
		System.out.println("arr1[2] = " + arr1[2]);
		System.out.println();
		
		//2. 배열 값 저장(초기화)
		arr1[0] = 10;
		arr1[1] = 20;
		arr1[2] = 30;
		arr1[3] = 40;
		arr1[4] = 50;
	//	arr1[5] = 60; //err
		System.out.println("배열 길이: " + arr1.length);
		System.out.println("배열 값 저장 후");
		for (int i = 0; i < arr1.length; i++) {
			System.out.println("arr[" + i + "]" + arr1[i]);
		}
		System.out.println();
		
		//3. 배열 선언 + 초기화
		int[] arr2;//선언
		arr2 = new int[] {0,1,2,3,4,5}; //초기화
		
		int[] arr3 = {0,1,2,3,4}; //선언+초기화
		
		System.out.println("arr2 출력");
		for (int i = 0; i < arr2.length; i++) {
			System.out.print(arr2[i] + " ");
		}
		System.out.println();
		
		//4. 배열 값 변경
		arr2[2] = 100;
		
		System.out.println("값 변경 후");
		for (int i = 0; i < arr2.length; i++) {
			System.out.print(arr2[i] + " ");
		}
	}
	
	
}
