package practice.practice.chapter04_Loop;

public class Loop_Example09 {

	public static void main(String[] args) {
/*
	1번									2번
	A									A
	AB									BA
	ABC									CBA
	ABCD								DCBA
	ABCDE								EDCBA
	ABCDEF								FEDCBA
	ABCDEFG								GFEDCBA
 */
		//1번
		// A = 65, E = 69
		for (int i = 'A'; i <= 'G'; i++) {
			for (char j = 'A'; j <= i; j++) {
				System.out.print(j);
			}
			System.out.println();
		}
		System.out.println("======================");

		//2번
		for (int i = 'A'; i <= 'G'; i++) {
			for (int j = i; j >= 'A'; j--) {
				System.out.print((char) j);
			}
			System.out.println();
		}
	}

}
