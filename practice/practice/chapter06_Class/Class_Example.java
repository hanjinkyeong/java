package practice.practice.chapter06_Class;

public class Class_Example {
	public static void main(String[] args) {
		/**
		 * 인스턴스 생성
		 * 정보출력
		 * 입금 +
		 * 출금 -
		 * 정보출력
		 */
		
			BankAccount owner = new BankAccount("한진경");
			owner.ownerInfo();
			System.out.println();
			owner.deposit(5000);
			System.out.println();
			owner.withdraw(3000);
			System.out.println();
			owner.withdraw(10000);
			System.out.println();
			owner.ownerInfo();
			
			
		
	}
}
