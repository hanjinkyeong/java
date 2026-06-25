package practice;

import java.util.ArrayList;
import java.util.Scanner;


import java.util.ArrayList;
import java.util.Scanner;
	
	// 사용자 정의 예외
	class InsufficientBalanceException extends Exception {
		
		public InsufficientBalanceException(String message) {
			super(message);
		}
	}
	
	// 추상 클래스
	abstract class Account {
		
		protected String accountNumber;
		protected String owner;
		protected int balance;
		
		public Account(String accountNumber,
					   String owner,
					   int balance) {
			
			this.accountNumber = accountNumber;
			this.owner = owner;
			this.balance = balance;
		}
		
		public void deposit(int money) {
			
			if(money <= 0) {
				System.out.println("입금 금액은 0보다 커야 합니다.");
				return;
			}
			
			balance += money;
		}
		
		public void withdraw(int money)
				throws InsufficientBalanceException {
			
			if(money <= 0) {
				System.out.println("출금 금액은 0보다 커야 합니다.");
				return;
			}
			
			if(balance < money) {
				throw new InsufficientBalanceException(
						"잔액이 부족합니다."
				);
			}
			
			balance -= money;
		}
		
		// 오버라이딩 대상
		public abstract double calculateInterest();
		
		@Override
		public String toString() {
			
			return String.format(
					"계좌번호 : %s | 예금주 : %s | 잔액 : %,d원",
					accountNumber,
					owner,
					balance
			);
		}
	}
	
	// 예금 계좌
	class SavingAccount extends Account {
		
		public SavingAccount(String accountNumber,
							 String owner,
							 int balance) {
			
			super(accountNumber, owner, balance);
		}
		
		@Override
		public double calculateInterest() {
			
			return balance * 0.03;
		}
	}
	
	// 입출금 계좌
	class CheckingAccount extends Account {
		
		public CheckingAccount(String accountNumber,
							   String owner,
							   int balance) {
			
			super(accountNumber, owner, balance);
		}
		
		@Override
		public double calculateInterest() {
			
			return balance * 0.01;
		}
	}
	
	// 은행
	class Bank {
		
		private ArrayList<Account> accounts =
				new ArrayList<>();
		
		// 계좌 추가
		public void addAccount(Account account) {
			
			accounts.add(account);
		}
		
		// 계좌 찾기
		public Account findAccount(String accountNumber) {
			
			for(Account account : accounts) {
				
				if(account.accountNumber.equals(accountNumber)) {
					return account;
				}
			}
			
			return null;
		}
		
		// 전체 조회
		public void printAccounts() {
			
			if(accounts.isEmpty()) {
				
				System.out.println("등록된 계좌가 없습니다.");
				return;
			}
			
			for(Account account : accounts) {
				
				System.out.println(account);
				
				System.out.printf(
						"예상 이자 : %.0f원%n",
						account.calculateInterest()
				);
				
				System.out.println("----------------------");
			}
		}
	}
	
	// 메인
	public class 예1 {
		
		public static void main(String[] args) {
			
			Scanner sc = new Scanner(System.in);
			
			Bank bank = new Bank();
			
			while(true) {
				
				System.out.println();
				System.out.println("===== 은행 관리 프로그램 =====");
				System.out.println("1. 계좌 생성");
				System.out.println("2. 입금");
				System.out.println("3. 출금");
				System.out.println("4. 계좌 조회");
				System.out.println("5. 종료");
				System.out.print("선택 : ");
				
				int menu = sc.nextInt();
				
				switch(menu) {
					
					case 1:
						
						System.out.println("1. 예금계좌");
						System.out.println("2. 입출금계좌");
						System.out.print("선택 : ");
						
						int type = sc.nextInt();
						
						System.out.print("계좌번호 : ");
						String number = sc.next();
						
						System.out.print("예금주 : ");
						String owner = sc.next();
						
						System.out.print("초기금액 : ");
						int balance = sc.nextInt();
						
						if(type == 1) {
							
							bank.addAccount(
									new SavingAccount(
											number,
											owner,
											balance
									)
							);
							
						} else {
							
							bank.addAccount(
									new CheckingAccount(
											number,
											owner,
											balance
									)
							);
						}
						
						System.out.println("계좌 생성 완료");
						break;
					
					case 2:
						
						System.out.print("계좌번호 : ");
						number = sc.next();
						
						Account depositAccount =
								bank.findAccount(number);
						
						if(depositAccount == null) {
							
							System.out.println("존재하지 않는 계좌입니다.");
							break;
						}
						
						System.out.print("입금액 : ");
						int depositMoney = sc.nextInt();
						
						depositAccount.deposit(depositMoney);
						
						System.out.println("입금 완료");
						break;
					
					case 3:
						
						System.out.print("계좌번호 : ");
						number = sc.next();
						
						Account withdrawAccount =
								bank.findAccount(number);
						
						if(withdrawAccount == null) {
							
							System.out.println("존재하지 않는 계좌입니다.");
							break;
						}
						
						System.out.print("출금액 : ");
						int withdrawMoney = sc.nextInt();
						
						try {
							
							withdrawAccount.withdraw(
									withdrawMoney
							);
							
							System.out.println("출금 완료");
							
						} catch
						(InsufficientBalanceException e) {
							
							System.out.println(
									e.getMessage()
							);
						}
						
						break;
					
					case 4:
						
						bank.printAccounts();
						break;
					
					case 5:
						
						System.out.println("프로그램 종료");
						sc.close();
						return;
					
					default:
						
						System.out.println(
								"잘못된 메뉴입니다."
						);
				}
			}
		}
	}


