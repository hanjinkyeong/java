package chapter.chapter12_Generic;

class OrderSystem<T,U>{
	void processOrder(T productName, U quantity){
		System.out.println("주문 상품: " + productName);
		System.out.println("수량: " + quantity);
	}
	//메서드 제네릭 (클래스와 독립적)
	<K,V> void printInfo(K key, V value){
		System.out.println("정보: " + key + " = " + value);
	}
}
public class C103_GenericMethod3 {
	public static void main(String[] args) {
		OrderSystem<String, Integer> order = new OrderSystem<>();
		
		//클래스 제네릭 사용
		order.processOrder("노트북",2);
//		order.processOrder(2,"노트북"); //err
		
		//메서드 제네릭 사용
		order.printInfo("할인율",0.15); //String, Double
		order.printInfo("재고 여부",true); //String, boolean
		
		//타입을 직접 지정해서 호출할 수 있음.
		order.<Double,Character>printInfo(3.5,'A');
	}
}
