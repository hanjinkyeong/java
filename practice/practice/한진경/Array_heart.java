package practice.practice.한진경;

public class Array_heart {
	public static void main(String[] args) {
		String[][] hrt = new String[][] {
			{"*","*"," ","*","*"},
			{"*","*","*","*","*"},
			{" ","*","*","*"," "},
			{" "," ","*"," "," "}
		};
		for (int i = 0; i < hrt.length; i++) {
			for (int j = 0; j < hrt[i].length; j++) {
				System.out.print(hrt[i][j]);
			}
			System.out.println();
		}
	}
}
