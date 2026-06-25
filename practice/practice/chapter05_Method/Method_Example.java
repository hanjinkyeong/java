package practice.practice.chapter05_Method;

import java.util.Scanner;

/*
	기능 상세
	1. 입금
		입금 금액을 입력받는다.
		기존 잔액에 금액을 더한다.
		"입금 완료"를 출력한다.
		
	2. 출금
		출금 금액을 입력받는다.
		현재 잔액보다 출금 금액이 크면
		→ "잔액이 부족합니다." 출력
		그렇지 않으면
		→ 잔액에서 금액을 차감하고 "출금 완료" 출력
		
	3. 잔액조회
		현재 잔액을 출력한다.
		
	4. 종료
		"프로그램 종료"를 출력하고 프로그램을 종료한다.
		
	* 추가 조건 *
		초기 잔액은 0원으로 설정한다.
		메뉴 선택은 무한 반복으로 처리한다.
		각 기능(입금, 출금, 잔액조회)은 별도의 메서드로 구현한다.
		입금/출금 후 변경된 잔액은 반드시 반환하여 반영한다.
		
	- Ex.
		실행 예1				실행 예2				실행 예3				실행 예4
		===== ATM =====		===== ATM =====		===== ATM =====		===== ATM =====
		1. 입금				1. 입금				1. 입금				1. 입금
		2. 출금				2. 출금				2. 출금				2. 출금
		3. 잔액조회			3. 잔액조회			3. 잔액조회			3. 잔액조회
		4. 종료				4. 종료				4. 종료				4. 종료
		선택 : 1				선택 : 3				선택 : 2				선택 : 4
		입금 금액 : 5000		현재 잔액 : 5000		출금 금액 : 2000		프로그램 종료
		입금 완료								출금 완료
 */
class bank {
	
	
	private int charge;
	
	public bank(int charge) {
		this.charge = charge;
	}
	
	public int getCharge() {
		return charge;
	}
	
	public void setCharge(int charge) {
		this.charge = charge;
	}
	
	public void deposit(int d){
		System.out.println("입금 완료");
		charge += d;
	}
	
	public void withdraw(int w) {
		if(charge>=w){
		System.out.println("출금 완료");
		charge -= w;}
		else System.out.println("잔액이 부족합니다.");
	}
	
	public void showInfo (){
		System.out.println("현재 잔액: " + charge);
	}
	
}
public class Method_Example {
	
	public static void main(String[] args) {
		bank b = new bank(0);
		Scanner scan = new Scanner(System.in);
		
		
		while (true) {
			System.out.print("===== ATM =====\n1. 입금\n2. 출금\n3. 잔액조회\n4. 종료\n선택: ");
			int num = scan.nextInt();
			
			switch (num) {
				case 1:
					System.out.print("입금 금액: ");
					int d = scan.nextInt();
					b.deposit(d);
					break;
				case 2:
					System.out.print("출금 금액: ");
					int w = scan.nextInt();
					b.withdraw(w);
					break;
				case 3:
					System.out.print("현재 잔액: ");
					b.showInfo();
					break;
				case 4:
					System.out.print("프로그램 종료");
					return;
					
				default:
					System.out.print("잘못 입력하셨습니다.");
					break;
			}
		}
		
	}
}