package practice.practice.chapter03_Condition;

import java.util.Scanner;

public class Switch_Example03 {
	
	public static void main(String[] args) {
		/*
			자판기 프로그램
			
			메뉴
			1. 콜라   (1500원)
			2. 사이다 (1400원)
			3. 커피   (1200원)
			4. 물     (800원)
			
			돈과 메뉴번호를 입력받아 음료와 거스름돈을 출력하세요.
			
			실행 예
			금액 입력: 2000
			메뉴 선택(1~4): 1
			콜라가 나왔습니다.
			거스름돈: 500원
		*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.print("금액 입력: ");
		int m = scan.nextInt();
		
		if(m<800){
			System.out.printf("금액이 부족합니다. 거스름돈 : %d원",m);
		} else if (m<1200) {  // 800 < m  && m < 1200
			System.out.println("메뉴 선택(1): ");
			int a1 = scan.nextInt();
			switch (a1){
				case 1 :
					System.out.printf("물이 나왔습니다. 거스름돈 : %d원",m-800); break;
				default:
					System.out.printf("금액이 부족합니다. 거스름돈 : %d원",m);
			}
		} else if(m<1400){
			System.out.println("메뉴 선택(1~2): ");
			int a2=scan.nextInt();
			switch (a2){
				case 1 :
					System.out.printf("물이 나왔습니다. 거스름돈 : %d원",m-800); break;
				case 2:
					System.out.printf("커피가 나왔습니다. 거스름돈 : %d원",m-1200); break;
				case 3,4:
					System.out.printf("금액이 부족합니다. 거스름돈 : %d원",m);break;
				default:
					System.out.printf("잘못 누르셨습니다. 다시 주문해주세요. 거스름돈 : %d원",m);
			}
		}else if(m<1500){
			System.out.println("메뉴 선택(1~3): ");
			int a3=scan.nextInt();
			switch (a3){
				case 1 :
					System.out.printf("물이 나왔습니다. 거스름돈 : %d원",m-800); break;
				case 2:
					System.out.printf("커피가 나왔습니다. 거스름돈 : %d원",m-1200); break;
				case 3:
					System.out.printf("사이다가 나왔습니다. 거스름돈 : %d원",m-1400); break;
				case 4:
					System.out.printf("금액이 부족합니다. 거스름돈 : %d원",m); break;
				default:
					System.out.printf("잘못 누르셨습니다. 다시 주문해주세요. 거스름돈 : %d원",m);
			}
		}
		if(m>=1500){
			System.out.println("메뉴 선택(1~4): ");
			int a4=scan.nextInt();
			switch (a4){
				case 1 :
					System.out.printf("물이 나왔습니다. 거스름돈 : %d원",m-800); break;
				case 2:
					System.out.printf("커피가 나왔습니다. 거스름돈 : %d원",m-1200); break;
				case 3:
					System.out.printf("사이다가 나왔습니다. 거스름돈 : %d원",m-1400); break;
				case 4:
					System.out.printf("콜라가 나왔습니다. 거스름돈 : %d원",m-1500); break;
				default:
					System.out.printf("잘못 누르셨습니다. 다시 주문해주세요. 거스름돈 : %d원",m);
			}
		}
		
		//나중에 깔끔하게 로직 다시 짜보기
		//출력문을 하나로만 해서 같은 출력문이 나오지 않게
		//변수 선언 int money, int charge, String menu로 통일
		
		
		
	}
}
