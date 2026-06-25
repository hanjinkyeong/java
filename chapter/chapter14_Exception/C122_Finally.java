package chapter.chapter14_Exception;

import java.util.Scanner;

/*
	[ finally ]
	finally 블록은 예외 발생 여부와 상관없이 항상 마지막에 실행되는 영역
	
	주 목적
	1. 마무리 작업
	2. 자원 해제 (close)
 */
public class C122_Finally {
	public static void main(String[] args) {
		//1. finally 예시
		System.out.println("===finally===");
		
		try {
			System.out.println("접속");
			System.out.println("전송");
			//		throw new Exception("강제로 예외 발생");
		} catch (Exception e) {
			System.out.println("catch 실행: " + e.getMessage());
		} finally {
			System.out.println("해제");
		}
		System.out.println();
		
		//2. Scanner 예시
		System.out.println("===Scanner close===");
		Scanner scan = null;
		
		try {
			scan = new Scanner(System.in);
			System.out.print("숫자 입력: ");
			int num = scan.nextInt();
			System.out.println("입력한 값: " + num);
		} catch (Exception e) {
			System.out.println("입력 예외 발생");
		}finally {
			if(scan != null){
				scan.close(); //위치 중요
				System.out.println("Scanner 해제 완료");
			}
		}
		
		//3. try-with-resources
		System.out.println("===try-with-resources===");
		
		try(Scanner scan2 = new Scanner(System.in)) {
			System.out.print("숫자 입력: ");
			int num = scan2.nextInt();
			System.out.println("입력한 값: " + num);
		}catch (Exception e){
			System.out.println("입력 예외 발생");
		}finally {
			System.out.println("예외 발생 여부와 관계없이 실행");
		}
		
		System.out.println("프로그램 종료");
	}
}
