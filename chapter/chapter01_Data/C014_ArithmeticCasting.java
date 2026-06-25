package chapter.chapter01_Data;

public class C014_ArithmeticCasting {
	public static void main(String[] args) {
		/* [산술 형 변환 (Arithmetic Casting)]
		연산할 떄 자동으로 타입이 변환되는 현상
		
		규칙
		1. byte, short, char는 연산 시 int로 변환된다.
		2. 서로 다른 타입끼리 연산하면 더 큰 타입으로 변환된다.
		 */
		
		//char + char -> int
		char ch1 = 'A';
		char ch2 = 'B';
		int result = ch1+ ch2;
		System.out.println(result);
		
		//int + double -> double
		int iNum = 5;
		double dNum = 5.8;
		double result2 = iNum + dNum;
		System.out.println(result2);
		
		//나눗셈 주의 ( / , % )
		int x = 7;
		int y =2;
		double result3 = (double) x/y; //(double) 없으면 몫만 구한다 -> 3
		System.out.println(result3); //-> 3.5
		
		// 연산자 / : 정수만 (몫만 나옴)
		// 연산자 % : 실수도 계산 (나머지만 나옴)
		
		/* 증가 연산자 : num++ or ++num
		ex) int num = 100;
			int result = 0;
			result = num++;
			-> result '101' 출력
			감소 연산자 : num-- or --num
		 */
		
		int num = 4;
		num += 5;
		System.out.println(num);
		
	}
}
