package chapter.chapter02_Operator;

public class C018_Operator4 {
	public static void main(String[] args) {
		// 논리 연산자
		// && : AND 연산자
		// || : OR 연산자
		
		int num1 =10;
		int num2 =20;
		boolean flag;
		
		//AND : 둘 다 true 여야 true
		flag = (num1 > 0) && (num2 > 0);
		System.out.println(flag);
		flag = (num1 < 0) && (num2 > 0);
		System.out.println(flag);
		
		//OR : 하나라도 true면 true
		flag = (num1 < 0) || (num2 > 0);
		System.out.println(flag);
		
		//NOT : true -> false, false -> true
		System.out.println("!flag : " + !flag);
		
		// 단락 평가
		int num = 10;
		int i = 2;
		
		//앞의 값이 false면 뒤의 식은 계산하지 않는다
		boolean value = ((num = num+10)<10)
				&&
				((i = i+2)<10); //앞이 거짓이라 이 식은 계산 안함 -> i : 2 나옴
		System.out.println("value : "+value);
		System.out.println("num : "+num);
		System.out.println("i :"+i);
		
		num = 10;
		i = 2;
		value = ((num +=10)>10)
				|| //또는
				((i = i + 2)<10); //식의 위치에 따라 실행여부가 달라진다 뒤 식은 계산안함
		System.out.println("value: "+value);
		System.out.println("num:"+num);
		System.out.println("i : "+i);
		
	}
}
