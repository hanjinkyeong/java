package practice.practice.chapter07_Array;

public class Array_Example05 {
	
	public static void main(String[] args) {
/*
		아래와 같이 역순으로 출력하시오.
		
		원래 배열: 브레드 윌크 초코 소세지 치즈
		역순 출력: 치즈 소세지 초코 윌크 브레드
 */
		String[] arr = new String[]{"브레드","윌크","초코","소세지","치즈"};
		System.out.print("원래 배열: ");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
		System.out.print("역순 출력: ");
		for (int i = arr.length-1; i >= 0  ; i--) {
			System.out.print(arr[i] + " ");
		}
	}
}