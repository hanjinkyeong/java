package practice.practice.chapter13_Collection;

import java.util.Random;
import java.util.Scanner;
import java.util.TreeSet;

/*
	[ 실습예제 ] 로또 번호 생성 프로그램 만들기
	- 기존 로또만들기 예제를 컬렉션으로 해보기
	
	1. 사용자에게 생성할 로또 번호 세트 개수를 입력받는다.
	2. 입력한 개수만큼 반복하여 로또 번호를 생성한다.
	3. 각 로또 세트는 다음 조건을 만족해야 한다.
	   - 번호는 총 6개 생성
	   - 숫자 범위는 1 ~ 45
	   - 번호는 중복되면 안된다
	   - 번호는 오름차순 정렬되어 출력되어야 한다
	   
	   힌트
	   TreeSet을 사용하면
	   - 중복 제거
	   - 자동 정렬
	   이 가능하다.
	4. 출력 형식
	   =================================
	    *오늘의 행운번호[ 1]:  3 11 18 22 34 41
	    *오늘의 행운번호[ 2]:  5  9 16 21 33 44
	   =================================
	5. 숫자가 아닌 값이 입력되면
	   "숫자만 입력 가능합니다." 를 출력하고 프로그램을 종료한다.
*/
public class Collection_Example {
	
	// 유지보수를 위한 상수 설정
	private static final int LOTTO_COUNT = 6;
	private static final int MAX_NUMBER = 45;
	
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		System.out.print("받고 싶은 행운번호의 개수를 입력해주세요: ");
		Random random = new Random();
		
		// 숫자 입력 검증 (if문만 쓰려면 무조건 문자열로 받고 검사해야 한다)
		//위치 매우 중요
		if (!scan.hasNextInt()) {
			System.out.println("숫자만 입력 가능합니다.");
			return;
		}
		int setCount = scan.nextInt();
		System.out.println("=================================");
		
		for (int i = 1; i <= setCount; i++) {
			
			TreeSet<Integer> lotto = new TreeSet<>();
			
			// 번호 6개 채울 때까지 반복
			while (lotto.size() < LOTTO_COUNT) {
				int num = random.nextInt(MAX_NUMBER) + 1;
				lotto.add(num);
			}
			// 출력
			System.out.print("*오늘의 행운번호[" + i + "]: ");
			for (int n : lotto) {
				System.out.print(n + " ");
			}
			System.out.println();
		}
		System.out.println("=================================");
		
		scan.close();
	}
		
}
