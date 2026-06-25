package practice.practice.한진경.혼자만들어본거;

import java.util.Random;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Random rand = new Random();
		
		// 플레이어 생성
		System.out.print("플레이어 이름: ");
		String name = sc.next();
		
		Player p = new Player(name, 100, 20);
		
		// 몬스터 랜덤 생성
		String[] monsters = {"슬라임", "고블린", "오크"};
		int mIndex = rand.nextInt(3);
		
		Monster m = new Monster(
				monsters[mIndex],
				80 + rand.nextInt(40),
				10 + rand.nextInt(15)
		);
		
		System.out.println("\n전투 시작!");
		System.out.println("몬스터: " + m.name);
		
		// 전투 루프
		while (p.hp > 0 && m.hp > 0) {
			
			System.out.println("\n1. 공격  2. 도망");
			int choice = sc.nextInt();
			
			if (choice == 1) {
				
				// 플레이어 공격
				m.hp -= p.atk;
				System.out.println("플레이어 공격! 몬스터 HP: " + m.hp);
				
				if (m.hp <= 0) break;
				
				// 몬스터 반격
				p.hp -= m.atk;
				System.out.println("몬스터 공격! 플레이어 HP: " + p.hp);
				
			} else {
				System.out.println("도망쳤습니다!");
				return;
			}
		}
		
		// 결과
		System.out.println("\n=== 결과 ===");
		
		if (p.hp > 0) {
			System.out.println("승리!");
		} else {
			System.out.println("패배...");
		}
	}
}