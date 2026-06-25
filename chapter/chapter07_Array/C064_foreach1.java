package chapter.chapter07_Array;

public class C064_foreach1 {
	public static void main(String[] args) {
		/*
			[enhanced for문 (foreach)]
			-배열이나 컬렉션(List, Set 등)을 간단하게 순회할 때 사용하는 반복문
			
			기본구조
			for(데이터 타입 변수: 배열 또는 컬렉션){
			반복할 코드
			}
		 */
		
		int[] score = {88,94,72,75,23};
		int sum = 0;
		
		//배열 순회
		for (int s : score){ //많이 씀
			sum+=s;
		}
		System.out.println("총점 : " + sum);
		System.out.println("평균 : " + (double)sum / score.length);
		
		System.out.println("===foreach 특징===");
		int[] score2 = {88,94,72,75,23};
		for(int s : score2){
			s++;
			System.out.print(s + " ");
		}
		System.out.println();
		
		//원본 확인
		System.out.println("score2[0] = " + score2[0]);
		
	}
}
