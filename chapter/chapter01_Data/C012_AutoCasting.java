package chapter.chapter01_Data; //폴더명

public class C012_AutoCasting { //클래스명
	public static void main(String[] args) {
		/*
		[자동 형 변환 (Casting)]
		작은 타입 -> 큰 타입으로 변환될 때 자동으로 형 변환이 발생
		
		byte-> short -> int -> long -> float -> double
		char -> int
		 */
		//byte -> int
		byte bNum = 10;
		int iNum = bNum;
		
		System.out.println("byte: "+bNum);
		System.out.println("int: "+iNum);
		
		//int -> float
		int iNum2 = 20;
		float fNum = iNum2;                       //shift + enter 누르면 다음 줄로 넘어갈 수 있음
		
		System.out.println("int: "+iNum2);
		System.out.println("float: "+fNum);
		
		//char -> int
		char ch = 'A';
		int code = ch;
		
		System.out.println("char: "+ch);
		System.out.println("int: "+code);
		
		
		
	}
}
