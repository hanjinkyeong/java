package chapter.chapter01_Data;

public class C013_Casting {
	public static void main(String[] args) {
		/* 강제 형 변환 (Explicit Casting)
		큰 타입 -> 작은 타입으로 변환할 때 개발자가 직접 형 변환을 해야함
		(주의) 데이터 손실 위험이 있음
		
		작성: (변환하고자 하는 데이터타입) 변수
		 */
		//double -> int
		double dNum = 3.14;
		int iNum = (int) dNum;
		
		System.out.println(dNum);
		System.out.println(iNum);
		
		//int->byte
		int iNum2 = 130;
		byte bNum = (byte) iNum2;
		
		System.out.println(iNum2);
		System.out.println(bNum);
		
		//char 형변환
		int code = 65;
		char ch = (char) code;
		
		System.out.println(code);
		System.out.println(ch);
		
		
		
	}
}
