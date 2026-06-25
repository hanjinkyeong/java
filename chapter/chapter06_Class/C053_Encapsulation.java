package chapter.chapter06_Class;
/*
	[ 캡슐화(encapsulation) ]
	멤버변수는 private로 외부접근을 막고
	getter / setter 메서드를 통해서만 접근하도록 한다.
	 */
class Member{
	private String id;
	private String password;
	private String phoneNumber;
	
	
	//우클릭 -> 생성 -> 생성자로 모두 선택 후 만듬
	public Member(String id, String password, String phoneNumber) {
		this.id = id;
		this.password = password;
		this.phoneNumber = phoneNumber;
	}
	//생성 -> getter ->id
	//id는 변경 불가 (읽기 전용)
	public String getId() {
		return id;
	}
	//생성 -> setter ->pw
	//	비밀번호는 조회불가 & 변경만 가능
	public void setPassword(String password) {
		this.password = password;
	}
	//생성 -> getter & setter -> pn
	//전화번호 조회 & 변경
	public String getPhoneNumber() { //member라는 클래스 안에서 정의된 메서드
		return phoneNumber;
	}
	
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	//회원 정보 출력
	public void showInfo(){
		System.out.println("[회원 정보]");
		System.out.println("아이디: " + id);
		System.out.println("전화번호: " + this.phoneNumber);
	}
}
public class C053_Encapsulation {
	public static void main(String[] args) {
		Member member1 = new Member("감자","1234","0000000000");
		
		//getter 사용
		System.out.println("아이디: " + member1.getId());
		System.out.println("전화번호: " + member1.getPhoneNumber());
		
		System.out.println("===전화번호 변경===");
		//setter 사용
		member1.setPhoneNumber("01076795067");
		member1.showInfo();
	}
	//private를 메서드를 통해 접근하도록 만들자
	//특정한 조건일때에만 조회, 수정 가능하도록 만드는 로직
	
}
