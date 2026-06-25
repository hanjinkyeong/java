package practice.practice.한진경;

import java.util.Scanner;

public class Threehang_Yeonsanja {
	public static void main(String[] args) {
		//조건연산자 (=삼항연산자)
		//조건식 ? 값1 : 값2
		
		int fatherAge = 45;
		int motherAge = 47;
		
		String result = fatherAge > motherAge
						? //true라면
							"아빠가 연상"
						: //false라면
							"엄마가 연상";
		System.out.println(result);
		
		int result2 = fatherAge > motherAge //숫자로 표현하려면 int로 설정해야함
						?
							10
						:
							20;
		System.out.println(result2);
		
		//입력을 통해서 결과 출력
		//되돌리기 : ctrl + z
		//앞으로 되돌리기 : ctrl + shift + z
		
		Scanner scan = new Scanner(System.in);
		
		System.out.print("아버지 나이: ");
		int fAge = scan.nextInt();
		System.out.print("어머니 나이: ");
		int mAge = scan.nextInt();
		
		String result3 = fAge > mAge
						?
							"아빠가 연상"
						:
							fAge == mAge
								?
									"동갑"
								:
									"엄마가 연상";
		System.out.println(result3);
		
		System.out.print("\n\n myAge : ");
		int myAge= scan.nextInt();
		System.out.print("dahyeAge : ");
		int dahyeAge= scan.nextInt();
		
		String result4 = myAge > dahyeAge
					?
					"진경이가 언니"
					:
					"다혜가 언니";
		
		result4 = myAge == dahyeAge      //String으로 한 번 선언을 해주었기 때문에 뺴고 작성해야 됨 (선언은 한번만)
					?
					"동갑내기"
					:
					result4;
		
		System.out.println(result4);
		
		
		
		
		
		
	}
}
