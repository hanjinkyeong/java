package chapter.chapter07_Array;

public class C065_Foreach2 {
	public static void main(String[] args) {
		int[][] score = {
				{77, 56, 70, 82},
				{23, 42, 64, 99},
				{81, 23, 46, 47}
		};
		for (int[] student :score){
			for(int subject : student)
				System.out.print(subject + " ");
			System.out.println();
		}
		
	}
}
