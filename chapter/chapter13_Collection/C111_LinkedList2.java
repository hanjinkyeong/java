package chapter.chapter13_Collection;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/*
	[Collections]
	Collection 객체(List, Set..)를 쉽게 조작할 수 있도록 도와주는 유틸리티 클래스
	
	대표적인 메서드
	sort(list)		정렬
	reverse(list)	역정렬
	shuffle(list)	무작위 섞기
	max(list)		최대값
	min(list)		최소값
 */
public class C111_LinkedList2 {
	public static void main(String[] args) {
	
		List<String> list = new LinkedList<>();
		list.add("장보고");
		list.add("김유신");
		list.add("강감찬");
		list.add("을지문덕");
		
		System.out.println("초기 데이터");
		print(list);
		
		System.out.println("===정렬 후===");
		Collections.sort(list);
		print(list);
		
		System.out.println("===역순 정렬===");
		Collections.reverse(list);
		print(list);
		
		System.out.println("===무작위 섞기===");
		Collections.shuffle(list);
		print(list);//실행할 때마다 랜덤한 정렬순서를 갖는다
		
		System.out.println("===최대값 & 최소값===");
		String max = Collections.max(list);
		String min = Collections.min(list);
		
		System.out.println("최대값: " + max);
		System.out.println("최소값: " + min);
		
		
	}
	static void print(List<String> list){
		for(String s : list){
			System.out.print(s + " ");
		}
		System.out.println();
	}
}
