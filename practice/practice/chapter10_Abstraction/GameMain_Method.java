package practice.practice.chapter10_Abstraction;


import java.util.Random;
import java.util.Scanner;

public class GameMain_Method {

	private static Scanner scan = new Scanner(System.in);
	private static Random ran = new Random();

	//메인 메뉴를 출력해주는 메서드
	public void printMenu() {
		System.out.println("""
				=== ABCDE_rpg ===
				1. 캐릭터 생성
				2. 캐릭터 정보
				3. 전직하기
				4. 기본 공격
				5. 스킬 사용
				0. 종료
				=================
				""");
		System.out.print("번호를 선택하세요 : ");
	}

	//출력 문구만 모아 놓은 메서드
	public void printText(int num) {
		switch (num) {
			case 1 -> System.out.println("게임을 종료합니다.");
			case 2 -> System.out.println("번호를 잘못 입력하셨습니다.");
			case 3 -> System.out.println("캐릭터를 생성하세요.");
			case 4 -> System.out.println("스킬을 배우지 않았습니다.");
		}
	}

	// 캐릭터를 생성하는 메서드
	public Novice createCharacter() {
		// TODO 1: novice 변수가 null이라 바로 쓰면 NullPointerException 남
		//         → new Novice() 로 먼저 객체를 만들어야 함 (이름은 나중에 setter로 설정)
		//         또는 이름 입력 받고 → 스탯 정해지면 → new Novice(name, str, dex, intel) 로 한 번에 생성

		Novice novice = null;
		System.out.println("캐릭터를 생성합니다.");
		System.out.print("사용하실 아이디를 입력해 주세요 : ");
		String id = scan.next();

		int choice = 0;
		int str = 0, dex = 0, intel = 0, sum = 0;

		// TODO 2: 스탯 총합이 15 이상일 때까지 반복해야 함
		//         → do-while 반복문 사용 권장
		//         → Math.random() * 10 + 1 로 1~10 랜덤 값 생성
		//         → str, dex, intel 각각 따로 굴리고 sum = str + dex + intel
		//         → sum < 15 이면 다시 반복


		// TODO 3: 스탯을 사용자에게 보여주고, 저장할지 다시 굴릴지 선택받기
		//         → System.out.println 으로 str, dex, intel 출력
		//         → "1.저장 / 2.재부여" 메뉴 출력 후 scan.nextInt() 로 입력 받기
		//         → 2를 선택하면 TODO 2 부분을 다시 실행 (반복문 조건에 포함시키면 깔끔)

		do{
			str = ran.nextInt(10) + 1;
			dex = ran.nextInt(10) + 1;
			intel = ran.nextInt(10) + 1;
			sum = str + dex + intel;

			if(sum < 15){
				continue;
			}else{
				System.out.println("힘: " + str + "  민첩: " + dex + "  지능: " + intel);
				System.out.println("1. 저장   2. 재부여");
				choice = scan.nextInt();
			}
		}while(choice == 2);

		// TODO 4: 최종적으로 Novice 객체를 생성해서 반환
		//         → new Novice(id, str, dex, intel) 로 생성
		//         → novice = new Novice(...) 로 저장 후 return novice

		novice = new Novice(id, str, dex, intel);
		return novice;
	}

	// 직업에 따라 인스턴스를 생성하는 메서드
	public Novice jobSelect(int num, Novice novice) {
		// TODO 5: 현재 캐릭터(novice)의 정보를 그대로 가져와서 새 직업 객체를 만들어야 함
		//         → novice.getName(), novice.getStrength(), novice.getDexterity(), novice.getIntelligence()
		//           로 기존 스탯을 꺼내온 뒤


		// TODO 6: switch(num) 으로 직업 선택
		//         → case 1: new Knights(name, str, dex, intel) 반환
		//         → case 2: new Thief(...)  반환
		//         → case 3: new Magician(...) 반환
		//         → Knights/Thief/Magician 은 모두 Novice 를 상속하니까 Novice 타입으로 반환 가능

		Novice character = null;

		String name = novice.getName();
		int str = novice.getStrength();
		int dex = novice.getDexterity();
		int intel = novice.getIntelligence();

		switch (num){
			case 1 -> character = new Knight(name, str, dex, intel);
			case 2 -> character = new Thief(name, str, dex, intel);
			case 3 -> character = new Magician(name, str, dex, intel);
		}

		return character; // ← null 말고 위에서 만든 객체 반환하면 됨
	}

	// 전직을 위해 번호를 입력받는 메서드
	public int numberInput() {
		int num = 0;
		while(num > 3 || num < 1) {
			System.out.println("=== 직업 종류 ===");
			System.out.println("1. 기사");
			System.out.println("2. 도적");
			System.out.println("3. 마법사");
			System.out.print("전직할 직업의 번호를 선택하세요 : ");
			num = scan.nextInt();
		}
		return num;
	}

	// 생성된 캐릭터의 정보를 보여 주는 메서드
	public void characterInfo(Novice novice) {
		// TODO 7: 아래 getter들이 호출은 되는데 출력이 없음
		//         → System.out.println("이름: " + novice.getName()) 이런 식으로 각각 출력
		//         → 직업은 novice.getJob() → Novice면 "평민", Knights면 "나이트" 자동 출력됨 (다형성!)
		System.out.println("이름: " + novice.getName());
		System.out.println("직업: " + novice.getJob());
		System.out.println("힘: " + novice.getStrength() + "  민첩: " + novice.getDexterity() + "  지능: " + novice.getIntelligence());
	}
}
