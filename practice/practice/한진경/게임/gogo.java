package practice.practice.한진경.게임;

import java.util.*;

class Player {
	String name;
	int hp;
	int atk;
	int healCount = 2; // 회복 제한
	
	Player(String name, int hp, int atk) {
		this.name = name;
		this.hp = hp;
		this.atk = atk;
	}
}

class Monster {
	String name;
	int hp;
	int atk;
	
	Monster(String name, int hp, int atk) {
		this.name = name;
		this.hp = hp;
		this.atk = atk;
	}
	
}

public class gogo {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Random rand = new Random();
		
		// ======================
		// 플레이어 생성
		// ======================
		System.out.print("이름 입력: ");
		Player p = new Player(sc.next(), 120, 25);
		
		// ======================
		// 몬스터 리스트 생성
		// ======================
		ArrayList<Monster> list = new ArrayList<>();
		
		list.add(new Monster("슬라임", 60, 10));
		list.add(new Monster("고블린", 80, 15));
		list.add(new Monster("오크", 120, 20));
		
		// 랜덤 몬스터 선택
		Monster m = list.get(rand.nextInt(list.size()));
		
		System.out.println("\n⚔ 전투 시작! 몬스터: " + m.name);
		
		// ======================
		// 전투 루프
		// ======================
		while (p.hp > 0 && m.hp > 0) {
			
			System.out.println("\n[1] 공격  [2] 회복  [3] 도망");
			int choice = sc.nextInt();
			
			if (choice == 1) {
				
				// ⭐ 크리티컬 시스템 (20%)
				int damage = p.atk;
				if (rand.nextInt(100) < 20) {
					damage *= 2;
					System.out.println("🔥 크리티컬!");
				}
				
				m.hp -= damage;
				System.out.println("몬스터에게 " + damage + " 데미지");
				
			} else if (choice == 2) {
				
				if (p.healCount > 0) {
					int heal = 30;
					p.hp += heal;
					p.healCount--;
					System.out.println("회복 +" + heal + " HP (남은 회복: " + p.healCount + ")");
				} else {
					System.out.println("회복 횟수 없음!");
				}
				
			} else {
				System.out.println("도망!");
				return;
			}
			
			// 몬스터 죽으면 종료
			if (m.hp <= 0) break;
			
			// 몬스터 공격
			p.hp -= m.atk;
			System.out.println("몬스터 공격! 내 HP: " + p.hp);
		}
		
		// ======================
		// 결과
		// ======================
		System.out.println("\n=== 결과 ===");
		
		if (p.hp > 0) {
			System.out.println("🎉 승리!");
		} else {
			System.out.println("💀 패배...");
		}
		
		// 보상
		if (p.hp > 0) {
			p.atk += 5;
			System.out.println("공격력 +5 상승!");
		}
		
		//몬스터 랭킹 정렬
		Collections.sort(list, new Comparator<Monster>() {
			@Override
			public int compare(Monster a, Monster b) {
				return b.hp - a.hp; // HP 높은 순
			}
		});
		
		//몬스터 랭킹 출력
		System.out.println("\n=== 몬스터 랭킹 ===");
		for (Monster mt : list) {
			System.out.println(mt.name + " HP: " + mt.hp);
		}
		
	}
}
