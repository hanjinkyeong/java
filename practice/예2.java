package practice;

import java.util.ArrayList;
import java.util.Scanner;

// 사용자 정의 예외
class BookNotFoundException extends Exception {
	
	public BookNotFoundException(String message) {
		super(message);
	}
}

class AlreadyBorrowedException extends Exception {
	
	public AlreadyBorrowedException(String message) {
		super(message);
	}
}

// 부모 클래스
class Book {
	
	protected String title;
	protected String author;
	protected boolean borrowed;
	
	public Book(String title, String author) {
		
		this.title = title;
		this.author = author;
		this.borrowed = false;
	}
	
	public String getTitle() {
		return title;
	}
	
	public boolean isBorrowed() {
		return borrowed;
	}
	
	public void borrow() {
		borrowed = true;
	}
	
	public void returnBook() {
		borrowed = false;
	}
	
	@Override
	public String toString() {
		
		return String.format(
				"[일반도서] 제목:%s | 저자:%s | 상태:%s",
				title,
				author,
				borrowed ? "대출중" : "대출가능"
		);
	}
}

// 소설책
class Novel extends Book {
	
	public Novel(String title, String author) {
		super(title, author);
	}
	
	@Override
	public String toString() {
		
		return String.format(
				"[소설] 제목:%s | 저자:%s | 상태:%s",
				title,
				author,
				borrowed ? "대출중" : "대출가능"
		);
	}
}

// 과학책
class ScienceBook extends Book {
	
	public ScienceBook(String title, String author) {
		super(title, author);
	}
	
	@Override
	public String toString() {
		
		return String.format(
				"[과학도서] 제목:%s | 저자:%s | 상태:%s",
				title,
				author,
				borrowed ? "대출중" : "대출가능"
		);
	}
}

// 도서관
class Library {
	
	private ArrayList<Book> books =
			new ArrayList<>();
	
	// 책 등록
	public void addBook(Book book) {
		
		books.add(book);
		
		System.out.println("책 등록 완료");
	}
	
	// 전체 조회
	public void printBooks() {
		
		if(books.isEmpty()) {
			
			System.out.println("등록된 책이 없습니다.");
			return;
		}
		
		for(Book book : books) {
			
			System.out.println(book);
		}
	}
	
	// 책 찾기
	private Book findBook(String title)
			throws BookNotFoundException {
		
		for(Book book : books) {
			
			if(book.getTitle().equals(title)) {
				return book;
			}
		}
		
		throw new BookNotFoundException(
				"해당 책이 존재하지 않습니다."
		);
	}
	
	// 대출
	public void borrowBook(String title)
			throws BookNotFoundException,
			AlreadyBorrowedException {
		
		Book book = findBook(title);
		
		if(book.isBorrowed()) {
			
			throw new AlreadyBorrowedException(
					"이미 대출 중인 책입니다."
			);
		}
		
		book.borrow();
		
		System.out.println("대출 완료");
	}
	
	// 반납
	public void returnBook(String title)
			throws BookNotFoundException {
		
		Book book = findBook(title);
		
		book.returnBook();
		
		System.out.println("반납 완료");
	}
}

// 메인
public class 예2 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		Library library = new Library();
		
		while(true) {
			
			System.out.println();
			System.out.println("===== 도서관 관리 시스템 =====");
			System.out.println("1. 책 등록");
			System.out.println("2. 책 목록 조회");
			System.out.println("3. 책 대출");
			System.out.println("4. 책 반납");
			System.out.println("5. 종료");
			System.out.print("선택 : ");
			
			int menu = sc.nextInt();
			sc.nextLine();
			
			switch(menu) {
				
				case 1:
					
					System.out.println("1. 소설");
					System.out.println("2. 과학도서");
					System.out.print("선택 : ");
					
					int type = sc.nextInt();
					sc.nextLine();
					
					System.out.print("제목 : ");
					String title = sc.nextLine();
					
					System.out.print("저자 : ");
					String author = sc.nextLine();
					
					if(type == 1) {
						
						library.addBook(
								new Novel(
										title,
										author
								)
						);
						
					} else {
						
						library.addBook(
								new ScienceBook(
										title,
										author
								)
						);
					}
					
					break;
				
				case 2:
					
					library.printBooks();
					break;
				
				case 3:
					
					System.out.print("대출할 책 제목 : ");
					title = sc.nextLine();
					
					try {
						
						library.borrowBook(title);
						
					} catch
					(BookNotFoundException |
					 AlreadyBorrowedException e) {
						
						System.out.println(
								e.getMessage()
						);
					}
					
					break;
				
				case 4:
					
					System.out.print("반납할 책 제목 : ");
					title = sc.nextLine();
					
					try {
						
						library.returnBook(title);
						
					} catch
					(BookNotFoundException e) {
						
						System.out.println(
								e.getMessage()
						);
					}
					
					break;
				
				case 5:
					
					System.out.println("프로그램 종료");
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


