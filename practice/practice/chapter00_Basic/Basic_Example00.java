package practice.practice.chapter00_Basic;

import java.util.Scanner;

public class Basic_Example00 {
	
	public static void main(String[] args) {
		//이동 단축키 : alt + shift + 방향키 위, 아래
		
		//입력을 받기 위해서는 입력객체가 필요하다
		Scanner sc = new Scanner(System.in);
		
		System.out.println("출력문");   //출력+개행
		System.out.print("출력문2");    // 출력
		System.out.println("출력문3");
		
		// next() vs nextline()
		System.out.print("단어 입력(next): ");
		String word = sc.next();
		
		// a \n
		sc.nextLine();  // 입력버퍼에 개행문자가 남아있으므로 제거
		
		System.out.print("문장 입력(nextline): ");
		String sentence = sc.nextLine();
		
		System.out.println("word: "+word);
		System.out.println("sentence: "+sentence);
		
		System.out.println("==============");
		System.out.print("나이 입력: ");
		int age = sc.nextInt();
		
		sc.nextLine(); //입력버퍼 제거
		
		System.out.print("주소 입력: ");
		String address = sc.nextLine();
		
		System.out.println("나이: "+ age);
		System.out.println("주소: "+ address);
		
	}

	
}
