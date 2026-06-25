package chapter.chapter07_Array;

public class C062_Array2D2 {
	public static void main(String[] args) {
		//2차원 배열 > 성적 처리
		int[][] score = {    //int[3][4]
				{77,56,70,82},
				{99,96,89,88},
				{81,69,62,80}
		};
		int classSum = 0; //전체 학급 성적
		int totalCnt = 0;
		
		System.out.println("===반별 성적===");
		for (int i = 0; i < score.length; i++) {
			int sum = 0; //학급 성적
			
			for (int j = 0; j < score[i].length; j++) {
				sum += score[i][j];
				totalCnt++;
			}
			double avg = (double) sum / score[i].length;
			System.out.printf("%d반 => 총점 : %d, 평균: %.2f\n",i+1,sum,avg);
			classSum += sum;
		}
		System.out.println();
		
		//전체 평균
		double totalAvg = (double)classSum /totalCnt;
		System.out.printf("학급 전체 평균: %.2f\n", totalAvg);
		System.out.println(totalCnt);
	}
}
