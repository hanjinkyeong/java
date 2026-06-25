package chapter.chapter02_Operator;

public class C016_Operator2 {
	public static void main(String[] args) {
		// 관계연산자
		int num = 10;
		
		System.out.println("num>3:"+(num >3));
		System.out.println("num<3:"+(num <3));
		System.out.println("num>=3:"+(num >=3));
		System.out.println("num>=3:"+(num >=3));
		System.out.println("num==3:"+(num ==3));
		System.out.println("num!=3:"+(num !=3));
		
		//복합 관계 연산자
		int num2 = 3;
		
		num2 +=3;
		System.out.println("num2 += 3 ->" +num2);
		num2 -=3;
		System.out.println("num2 -= 3 ->" +num2);
		num2 *=3;
		System.out.println("num2 *= 3 ->" +num2);
		num2 /=3;
		System.out.println("num2 /= 3 ->" +num2);
		num2 %= 3;
		System.out.println("num2 %= 3 ->" +num2);
		
		//실행 단축키 : shift + ctrl + F10
		//줄바꿈 : shift + enter
		//맨 뒤 / 앞 : fn + -> / fn + <-
		//코드복사 : ctrl + d
		
	}
}
