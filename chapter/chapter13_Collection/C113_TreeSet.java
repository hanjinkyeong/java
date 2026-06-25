package chapter.chapter13_Collection;

import java.util.Iterator;
import java.util.TreeSet;

/*
	[ TreeSet ]
	특징
	1. 중복 데이터를 저장할 수 없다.
	2. 저장될 때 자동으로 정렬된다.
	3. 내부적으로 이진트리 구조를 사용한다.
 */
public class C113_TreeSet {
	public static void main(String[] args) {
		TreeSet<Integer> ts = new TreeSet<>();
		
		ts.add(3);
		ts.add(2);
		ts.add(5);
		ts.add(1);
		ts.add(4);
		ts.add(2); //중복 데이터
		
		System.out.println("저장된 데이터 개수: " + ts.size()); //중복된거 빼고 갯수 셈
		System.out.println();
		
		System.out.println("===Iterator===");
		Iterator<Integer> it = ts.iterator();
		while(it.hasNext()){
			System.out.println(it.next());
		}
		System.out.println("===foreach===");
		for(Integer n : ts){
			System.out.println(n);
		}
		
		System.out.println("가장 작은 값: " + ts.first());
		System.out.println("가장 큰 값: " + ts.last());
		
		System.out.println("3보다 큰 값: " + ts.higher(3));
		System.out.println("3보다 작은 값: " + ts.lower(3));
	}
}
