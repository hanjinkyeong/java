package practice.practice.한진경;

public class For_heart {
	public static void main(String[] args) {
		for (int i = 0; i < 4; i++) {      // 4줄
			for (int j = 0; j < 5; j++) {  // 한 줄에 5칸
				if (i == 0 && (j == 0 || j == 1 || j == 3 || j == 4)) {
					System.out.print("*");
				} else if (i == 1) {
					System.out.print("*");
				} else if (i == 2 && (j == 1 || j == 2 || j == 3)) {
					System.out.print("*");
				} else if (i == 3 && j == 2) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
	}

