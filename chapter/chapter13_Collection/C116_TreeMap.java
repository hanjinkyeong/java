package chapter.chapter13_Collection;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/*
	[TreeMap]
	-Map 인터페이스의 구현 클래스
	-key를 기준으로 자동 정렬
	-내부적으로 이진 트리 구조를 사용
	-검색, 삽입, 삭제가 모두 정렬 상태로 유지
 */
public class C116_TreeMap {
	public static void main(String[] args) {
		TreeMap<Integer,String> treeMap = new TreeMap<>(); //<제너릭>
		
		//데이터 저장
		treeMap.put(1,"부산");
		treeMap.put(4,"대전");
		treeMap.put(3,"대구");
		treeMap.put(5,"광주");
		treeMap.put(2,"인천");
		treeMap.put(6,"울산");
		
		System.out.println("===TreeMap 전체 출력 (자동 정렬)===");
		System.out.println(treeMap);
		
		//저장된 Entry 개수
		System.out.println("총 Entry 수: " + treeMap.size());
		
		//값 검색
		String city = treeMap.get(1);
		System.out.println("Key 1의 값: " + city);
		
		//존재 여부 확인
		System.out.println("Key 3 존재 여부: " + treeMap.containsKey(3));
		System.out.println("Value 서울 존재 여부: " + treeMap.containsValue("서울"));
		
		//key 만 가져오기
		Set<Integer> keySet = treeMap.keySet();
		System.out.println("key 목록: " + keySet);
		
		//Iterator 사용
		System.out.println("===Iterator===");
		Iterator<Integer> keyIt = keySet.iterator();
		
		while (keyIt.hasNext()){
			Integer key = keyIt.next();
			String value = treeMap.get(key);
			System.out.println("키: " + key + ", 값: " + value);
		}
		System.out.println("===entrySet===");
		for(Map.Entry<Integer,String> entry : treeMap.entrySet()){
			System.out.println("키: " + entry.getKey() + ", 값: " + entry.getValue());
		}
		
		//데이터 삭제
		treeMap.remove(1);
		System.out.println("key 1 삭제 후 size: " + treeMap.size());
		
		//전체 삭제
		treeMap.clear();
		System.out.println("전체 삭제 후 size: " + treeMap.size());
		
		
	}
}
