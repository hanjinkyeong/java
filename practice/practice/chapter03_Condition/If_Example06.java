package practice.practice.chapter03_Condition;

import java.util.Scanner;

public class If_Example06 {
	
	public static void main(String[] args) {
		/*
			BMI 계산하기
			
			BMI = 몸무게(kg) / (키(m) * 키(m))

			BMI 기준
			- 저체중 : 18.5 미만
			- 정상   : 18.5 이상 ~ 23 미만
			- 과체중 : 23 이상 ~ 25 미만
			- 비만   : 25 이상
			
			키(cm)와 몸무게(kg)를 입력받아 BMI를 계산하고
			판정 결과를 출력하세요.

			실행 예
			키(cm): 180.8
			몸무게(kg): 80.5
			BMI 지수: 24.63 (과체중)
		*/
		Scanner scan = new Scanner(System.in);
		
		System.out.print("키(cm) : ");
		double tall = scan.nextDouble();
		System.out.print("몸무게(kg) : ");
		double weight = scan.nextDouble();
		
		double BMI = weight / ((tall*tall)/10000);
		
		if (BMI>=25){
			System.out.printf("BMI 지수: %.2f (비만)",BMI);
		} else if (BMI>=23) {
			System.out.printf("BMI 지수: %.2f (과체중)",BMI);
		} else if (BMI>=18.5){
			System.out.printf("BMI 지수: %.2f (정상)",BMI);
		} else {
			System.out.printf("BMI 지수: %.2f (저체중)",BMI);
		}
		
		
	}
}
