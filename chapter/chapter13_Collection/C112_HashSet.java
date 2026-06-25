package chapter.chapter13_Collection;

import java.util.*;

/*
	[Set]
	특징
		1. 중복 데이터를 저장할 수 없다.
		2. 저장 순서를 보장하지 않는다.
		3. 빠른 검색이 가능하다. (Hash)
 */
public class C112_HashSet {
	public static void main(String[] args) {
		Set<String> kangwon = new HashSet<>();
		kangwon.add("춘천시");
		kangwon.add("철원군");
		kangwon.add("정선군");
		kangwon.add("강릉시");
		kangwon.add("화천군");
		kangwon.add("춘천시"); //중복데이터
		
		System.out.println("저장된 데이터 개수: " + kangwon.size()); //중복 데이터는 저장하지 않는다
		
		System.out.println("===Iterator===");
		Iterator<String> it = kangwon.iterator();
		while(it.hasNext()){
			System.out.println(it.next());
		}
		
		System.out.println("===foreach===");
		for(String s : kangwon){
			System.out.println(s);
		}
		
		System.out.println("===데이터 존재 여부 확인===");
		if(kangwon.contains("강릉시")){
			System.out.println("강릉시는 Set에 존재합니다.");
		}
		
		System.out.println("===정렬===");
		List<String> listSet = new ArrayList<>(kangwon);
		
		Collections.sort(listSet);
		
		for(String s : listSet){
			System.out.println(s);
		}
	}
}
