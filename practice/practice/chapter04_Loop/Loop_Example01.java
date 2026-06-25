package practice.practice.chapter04_Loop;

public class Loop_Example01 {
	public static void main(String[] args) {
		/* 출력 결과:
		0 1 2 3 4 5 6 7 8 9
		1 2 3 4 5 6 7 8 9 10
		1 3 5 7 9
		0 2 4 6 8 10
		10 20 30 40 50 60 70 80 90 100
		5 4 3 2 1
		10000 1000 100 10 1
		 */
		for (int i = 0; i < 10; i++) {
			System.out.print(i+"\t"); //sout(i+" ");
		}
		System.out.println();
		for (int i = 1; i <=10 ; i++) {
			System.out.print(i+"\t");
		}
		System.out.println();
		for (int i = 0; i <=10 ; i++) {
			if(i%2==0)
				continue;
			System.out.print(i+"\t");
		}
		System.out.println();
		for (int i = 0; i <=10 ; i++) { //i+=2
			if(i%2!=0) //if 안써도 됨
				continue;
			System.out.print(i+"\t");
		}
		System.out.println();
		for (int i = 10; i <=100 ; i++) { //i+=10
			if(i%10!=0) //if 안써도됨
				continue;
			System.out.print(i+"\t");
		}
		System.out.println();
		for (int i = 5; i >=1 ; i--) {
			System.out.print(i+"\t");
		}
		System.out.println();
		//선생님풀이
		for (int i = 10000; i >0 ; i/=10) {
			System.out.print(i+" ");
		}
		
		
		
		
		
		
		
		
		
	}
}
