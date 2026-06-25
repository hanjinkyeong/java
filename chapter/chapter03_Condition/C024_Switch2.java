package chapter.chapter03_Condition;

public class C024_Switch2 {
	public static void main(String[] args) {
		
		//1. case 병합 처리
		int ranking = 3;
		
		switch (ranking){
			case 1 :
				System.out.println("대상입니다."); break;
			case 2: case 3: //2,3을 함께 처리
				System.out.println("우수상입니다."); break; //2,3 결과
			case 4: case 5: //4,5 함께 처리
				System.out.println("장려상입니다."); break; //4,5 결과
			default:
				System.out.println("수상 대상이 아닙니다.");
		}
		
		//2. 활용
		int month = 5;
		int days;
		
		switch (month){
			case 2:	days = 28; 	break;
			case 4: case 6: case 9: case 11:
				days =30; 		break;
			default: days = 31;
		}
		System.out.println(month + "월은" + days + "일 까지 있습니다.");
		
		
	}
}
