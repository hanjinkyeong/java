package chapter.chapter02_Operator;

public class C017_Operator3 {
	//증감 연산자
	//변수++, ++변수, 변수--, --변수
	public static void main(String[] args) {
		int value = 2;
		int a = ++value; //먼저 1 증가, 그 후 대입
		System.out.println("value= "+value+", a ="+a);
		
		value =2; //재할당
		a = value++; //먼저 대입, 그 후 1 증가
		System.out.println("value= "+value+", a ="+a);
		
		//부호 연산자
		int value2 = 8;
		value2 = -value2;
		System.out.println("변경 후 : "+value2);
		
		//문자열 연결 연산자
		System.out.println("영구와 "+"땡칠이");
		System.out.println("응답하라 "+19+88);
		System.out.println(19+88+" 응답하라"); //:107 응답하라
		System.out.println(""+19+88+" 응답하라"); //앞에 문자열이 먼저 와야 연결되어 출력함 : 1988 응답하라
		
		
		
		
		
	}
	
	
}
