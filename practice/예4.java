package practice;

import java.util.ArrayList;
import java.util.Scanner;

// 사용자 정의 예외
class OutOfStockException extends Exception {
	
	public OutOfStockException(String message) {
		super(message);
	}
}

// 부모 클래스
abstract class Product {
	
	protected String name;
	protected int price;
	protected int stock;
	
	public Product(String name,
				   int price,
				   int stock) {
		
		this.name = name;
		this.price = price;
		this.stock = stock;
	}
	
	public String getName() {
		return name;
	}
	
	public int getStock() {
		return stock;
	}
	
	public void decreaseStock(int quantity)
			throws OutOfStockException {
		
		if(stock < quantity) {
			
			throw new OutOfStockException(
					"재고가 부족합니다."
			);
		}
		
		stock -= quantity;
	}
	
	@Override
	public String toString() {
		
		return String.format(
				"상품명:%s | 가격:%,d원 | 재고:%d개",
				name,
				price,
				stock
		);
	}
}

// 식품
class Food extends Product {
	
	public Food(String name,
				int price,
				int stock) {
		
		super(name, price, stock);
	}
	
	@Override
	public String toString() {
		
		return "[식품] " + super.toString();
	}
}

// 전자제품
class Electronics extends Product {
	
	public Electronics(String name,
					   int price,
					   int stock) {
		
		super(name, price, stock);
	}
	
	@Override
	public String toString() {
		
		return "[전자제품] " + super.toString();
	}
}

// 쇼핑몰
class ShoppingMall {
	
	private ArrayList<Product> products =
			new ArrayList<>();
	
	// 상품 등록
	public void addProduct(Product product) {
		
		products.add(product);
		
		System.out.println("상품 등록 완료");
	}
	
	// 상품 찾기
	public Product findProduct(String name) {
		
		for(Product product : products) {
			
			if(product.getName().equals(name)) {
				return product;
			}
		}
		
		return null;
	}
	
	// 상품 목록
	public void printProducts() {
		
		if(products.isEmpty()) {
			
			System.out.println(
					"등록된 상품이 없습니다."
			);
			
			return;
		}
		
		for(Product product : products) {
			
			System.out.println(product);
		}
	}
	
	// 주문
	public void orderProduct(
			String name,
			int quantity)
			throws OutOfStockException {
		
		Product product =
				findProduct(name);
		
		if(product == null) {
			
			System.out.println(
					"존재하지 않는 상품입니다."
			);
			
			return;
		}
		
		product.decreaseStock(quantity);
		
		int totalPrice =
				quantity * product.price;
		
		System.out.printf(
				"주문 완료 | 결제금액 : %,d원%n",
				totalPrice
		);
	}
}

// 메인
public class 예4 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		ShoppingMall mall =
				new ShoppingMall();
		
		while(true) {
			
			System.out.println();
			System.out.println(
					"===== 쇼핑몰 시스템 ====="
			);
			
			System.out.println(
					"1. 상품 등록"
			);
			
			System.out.println(
					"2. 상품 조회"
			);
			
			System.out.println(
					"3. 상품 주문"
			);
			
			System.out.println(
					"4. 종료"
			);
			
			System.out.print("선택 : ");
			
			int menu = sc.nextInt();
			
			switch(menu) {
				
				case 1:
					
					System.out.println(
							"1. 식품"
					);
					
					System.out.println(
							"2. 전자제품"
					);
					
					System.out.print(
							"선택 : "
					);
					
					int type =
							sc.nextInt();
					
					System.out.print(
							"상품명 : "
					);
					
					String name =
							sc.next();
					
					System.out.print(
							"가격 : "
					);
					
					int price =
							sc.nextInt();
					
					System.out.print(
							"재고 : "
					);
					
					int stock =
							sc.nextInt();
					
					if(type == 1) {
						
						mall.addProduct(
								new Food(
										name,
										price,
										stock
								)
						);
						
					} else {
						
						mall.addProduct(
								new Electronics(
										name,
										price,
										stock
								)
						);
					}
					
					break;
				
				case 2:
					
					mall.printProducts();
					break;
				
				case 3:
					
					System.out.print(
							"상품명 : "
					);
					
					name = sc.next();
					
					System.out.print(
							"주문 수량 : "
					);
					
					int quantity =
							sc.nextInt();
					
					try {
						
						mall.orderProduct(
								name,
								quantity
						);
						
					} catch
					(OutOfStockException e) {
						
						System.out.println(
								e.getMessage()
						);
					}
					
					break;
				
				case 4:
					
					System.out.println(
							"프로그램 종료"
					);
					
					sc.close();
					
					return;
				
				default:
					
					System.out.println(
							"잘못된 메뉴입니다."
					);
			}
		}
	}
}


