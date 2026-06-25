package chapter.chapter05_Method;

public class C042_Method_ValueCheck {
	public static void main(String[] args) {
		System.out.println("=======기본형 전달=======");
		int num =2;
		getDouble(num); //기본형 데이터타입
		System.out.println("num = " + num);
		
		System.out.println("======배열 전달=======");
		int[] arr = {2,8,6};
		getDouble(arr); //참조형 데이터타입
		for (int i = 0; i < arr.length; i++) {
			System.out.println("arr[" + i + "] = " + arr[i]);
		}
	}
	//기본형 전달
	static int getDouble(int value) {
		value *= 2;
		System.out.println("method value = " + value);
		return value;
	}
	//객체 전달(배열)
	static void getDouble(int[] value){
		value[0] *= 2;
	}
	
	
}
