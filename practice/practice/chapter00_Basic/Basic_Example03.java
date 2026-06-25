package practice.practice.chapter00_Basic;

public class Basic_Example03 {
	public static void main(String[] args) {
		/*변수의 교환
		(직접적인 값의 대입이 아닌 변수를 통한 값 이동할 것)
		
		출력결과:
			교환 전
			x = 100
			y = 200
			교환 후
			x = 200
			y = 100
		 */
		
		int x = 100;
		int y = 200;
		
		
		System.out.println("교환 전: \n x =" + x + "\n y ="+ y);
		
		int a; //여기서 선언해야 꼬이지 않음
		a = x;
		x = y;
		y = a;
		
		System.out.println("교환 후: \n x =" + x + "\n y ="+ y);
		
		//순차적으로 일을 처리하기 때문에 교환 후 띄울 때 변수a 선언해준다
		
	}
}
