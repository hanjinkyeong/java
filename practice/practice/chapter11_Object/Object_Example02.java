package practice.practice.chapter11_Object;

/*
	상품(Product) 객체 비교 프로그램 만들기

	1. Product 클래스 생성 (record로 해도 됨)
	2. 상품 정보는 상품명(name)과 가격(price)을 가진다.
	3. 다음 static 메서드를 구현한다
		printProduct()   → 상품 정보 출력
		compareProduct() → 두 상품이 같은 상품인지 비교
	4. toString()을 오버라이딩하여
	   Product[name=노트북, price=1500000] 와 같이 출력되도록 만든다
	5. equals()을 오버라이딩하여
	   "상품명과 가격"이 같으면 같은 상품으로 판단한다.
	
	출력 예
	상품1 : Product[name=노트북, price=1500000]
	상품2 : Product[name=노트북, price=1500000]
	
	두 상품은 같은 상품입니다.
 */

import java.util.Objects;

public class Object_Example02 {
	
	public static void main(String[] args) {
		
		Product p1 = new Product("노트북", 1500000);
		Product p2 = new Product("노트북", 1500000);
		Product p3 = new Product("마우스", 20000);
		
		// 정보 출력
		printProduct(p1);
		printProduct(p2);
		printProduct(p3);
		
		// 상품 비교
		compareProduct(p1, p2);
		compareProduct(p1, p3);
		compareProduct(p2, p3);
	}
	
	// 상품 출력
	static void printProduct(Product p) {
		
		System.out.println(p); // toString() 자동 호출
	}
	
	// 상품 비교
	static void compareProduct(Product p1, Product p2) {
		
		System.out.println("\n상품 비교");
		
		if (p1.equals(p2)) {
			System.out.println("두 상품은 같은 상품입니다.");
		} else {
			System.out.println("두 상품은 다른 상품입니다.");
		}
	}
}


class Product {
	String name;
	int price;
	
	Product(String name, int price) {
		this.name = name;
		this.price = price;
	}
	
	// toString() 재정의
	@Override
	public String toString() {
		return "Product[name=" + name + ", price=" + price + "]";
	}
	
	// equals() 재정의
	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (!(obj instanceof Product)) return false;
		Product other = (Product) obj;
		return price == other.price && Objects.equals(name, other.name);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(name, price);
	}
}
