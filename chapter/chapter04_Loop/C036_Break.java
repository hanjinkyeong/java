package chapter.chapter04_Loop;

public class C036_Break {
	public static void main(String[] args) {
		/*
		[break]
		-가장 가까운 반복문 하나를 즉시 종료
		switch문에서도 사용
		중첩 반복문에서 사용하면, 자신을 감싸고 있는 가장 안쪽 반복문만 종료됨
		 */
		
		for (int i = 1; i <=10 ; i++) {
			if(i==7){
				break;
			}
			System.out.println("반복회차: "+i);
		}
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {
				if(i==3&&j==3){
					break;
				}
				System.out.print("* ");
			}
			System.out.println();
			
		}
		
		System.out.println("\n ===label break===");
		loop:
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {
				if(i==3&&j==3){
					break loop;
				}
				System.out.print("* ");
			}
			System.out.println();
			
		}
		
		
		
	}
}
