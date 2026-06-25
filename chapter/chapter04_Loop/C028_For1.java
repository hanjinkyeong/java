package chapter.chapter04_Loop;

public class C028_For1 {
	static int a; //main 밖 클래스 생성과 동시에 선언된 변수로 main안에서도 자유롭게 쓸 수 있음
	
	public static void main(String[] args) {
		//for : (초기화식 ; 조건식 ; 증감식){}
		for (int i =1; i<=5; i++) {
			System.out.println(i + "번 학생 성적 처리");
		}
		
		a =10; //static 내 변수 선언으로 메인 안에도 끌어다 쓸 수 있는 것
		//1-100 합
		int sum = 0;
		for(int i =1; i <= 100; i++){
			sum = sum + i;
		}
		System.out.println("1-100까지의 합: "+sum);
		
		// System.out.println(i); -> err :i가 for문 안에서만 적용되는 변수이기 때문
		
		//짝수 합
		//1
		int sum2 =0;
		for (int i =0; i<=100; i=i+2){
			sum2+=i;
		}
		System.out.println("짝수들의 합1= " + sum2);
		
		//2
		int sum3 = 0;
		for (int i = 0; i<=100; i++){
			if(i%2!=0)
				continue;
			sum3=sum3+i;
		}
		System.out.println("짝수들의 합2: " + sum3);
		
	}
	
	
	
}
