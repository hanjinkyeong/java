package practice.practice.chapter06_Class;

public class BankAccount {
	/*
    BankAccount 클래스 생성

    1. 외부에서 직접 접근할 수 없도록 private 멤버변수 선언
        - String owner   (계좌 주인)
        - int balance    (잔액)

    2. 생성자 생성
        - owner 를 파라미터로 받는다
        - balance 는 기본값 0으로 시작

    3. deposit(int money) 메서드 생성
        - 입금 기능
        - balance 에 money 를 더한다
        - "OO님 계좌에 XXX원이 입금되었습니다." 출력

    4. withdraw(int money) 메서드 생성
        - 출금 기능
        - 잔액이 부족하면
            "잔액이 부족합니다." 출력
        - 정상 출금이면
            balance 에서 money 차감
            "XXX원이 출금되었습니다." 출력

    5. info() 메서드 생성
        - 계좌 정보를 출력
        - 출력형식

        [홍길동님의 계좌]
        현재 잔액 : 5000원
*/
	
	private String owner;
	private  int balance;
	
	/* 나는 생성자를 따로따로 만듬 출력 떄 0으로 초기화
	public BankAccount(String owner) {
		this.owner = owner;
	}
	
	public BankAccount(int balance) {
		this.balance = balance;
	}
	*/
	
	public BankAccount(String owner) { //선생님 풀이
		this.owner = owner;
		this.balance = 0;
	}
	
	public String getOwner() {
		return owner;
	}
	
	public int getBalance() {
		return balance;
	}
	
	public void setBalance(int balance) {
		this.balance = balance;
	}
	
	public void deposit(int money){
		balance += money;
		System.out.println(owner + "님 계좌에 " + money + "원이 입금되었습니다.");
	}
	
	public void withdraw(int money){
		if(balance>=money){
			balance -= money;
			System.out.println(owner + "님 계좌에 " + money + "원이 출금되었습니다.");}
		else {
			System.out.println("잔액이 부족합니다.");
		}
		/*	선생님 풀이
		if(balance < money){
			System.out.println("잔액이 부족합니다.");
			return;
		}
		balance -= money;
		System.out.println(money + "원이 출금되었습니다.");
		 */
	}
	
	public void ownerInfo(){
		System.out.println("[" + owner + "님의 계좌]");
		System.out.println("현재 잔액: " + balance + "원");
	}
	
}
