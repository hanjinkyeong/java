package chapter.chapter03_Condition;

public class C023_Switch1 {
	public static void main(String[] args) {
		
		//switch - case문
		//하나의 변수 값을 기준으로 여러 경우를 비교할 떄 사용
		
		int ranking = 1;
		
		switch (ranking){
			case 1 :
				System.out.println("축하합니다. 금메달입니다.");
				System.out.println("ㅊㅋㅊㅋ");
				break;  //switch문 종료
			case 2 :
				System.out.println("은메달을 수여합니다.");
				break;
			case 3 :
				System.out.println("동메달입니다.");
				break;
			default: //써도 되고 안써도 된다
				System.out.println("참가상을 드립니다.");
				break; //이것도 default 쓰고나서 써도 되고 안써도 됨
		}
	}
}
