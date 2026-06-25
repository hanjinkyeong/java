package practice.practice.한진경;

/**
 * 메서드 이름: getMax
 * 매개변수: int[] arr
 * 반환값: int
 * int[] arr = {3, 7, 2, 9, 5};
 * → 결과: 9
 * int max = arr[0];
 * 더 큰 값 나오면 → max 바꾼다
 */
public class Method_5 {
	public static void main() {
		int[] arr = new int[5];
		for (int i = 0; i < arr.length; i++) {
			
			int max = arr[0];
			
		}
	}
	
public static void getMax (int[] arr){
	for (int i = 0; i < arr.length; i++) {
		int max = arr[0];
		for (int j = 0; j < i; j++) {
			if(arr[i] > arr[j])
				arr[i]=max;
		}
	}
	getMax(arr);
}
	
	}
