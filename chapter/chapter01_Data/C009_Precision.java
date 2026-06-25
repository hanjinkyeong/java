package chapter.chapter01_Data;

public class C009_Precision {
	public static void main(String[] args) {
		
		/* 정밀도 (Presicion)
		컴퓨터는 숫자를 비트(bit)로 저장한다.
		메모리 크기가 제한되어 있기 떄문에
		모든 실수를 정확하게 표현할 수 없다.
		
		*그래서 실수형 데이터는 표현 가능한 자리수(정밀도)가 존재.
		 */
		//Float - 4Byte (32bit), 약 7자리 정밀도
		Float value = 12345.123456789f;
		System.out.println("value: "+value);
		
		//double - 8Byte (64bit), 약 15자리 정밀도
		double value2 = 12345.12345678901234567890;
		System.out.println("double: "+value2);
		
		//오차 (2진수로 정확하게 0.1 같은 실수를 표현하지 못함)
		double num1 = 0.1;
		double num2 = 0.2;
		System.out.println(num1+num2);
	}
}
