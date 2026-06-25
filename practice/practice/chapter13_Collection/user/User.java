package practice.practice.chapter13_Collection.user;

public class User {
	// 클래스는 변수와 메서드를 가질 수 있다
	// 멤버 변수
	private String id;
	private String pw;
	private String name;
	private String phone;
	private String address;
	
	// 명시적 생성자(붕어빵 틀)
	public User(String id, String pw, String name, String phone, String address) {
		this.id = id;
		this.pw = pw;
		this.name = name;
		this.phone = phone;
		this.address = address;
		//인스턴스에 넣을 수 있는 변수로 생성(초기화 역할)
	}
	
	// toString()
	@Override 
	public String toString(){
		// object와는 다른 클래스, 문자열로 출력하도록 재정의
		return String.format(">이름: %s(%s), 핸드폰: %s, 주소: %s",this.name,this.id,this.phone,this.address);
	}
	
	//Accessor: Getter & Setter
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		//여기에 목적에 따라 조건문이든 뭐든 넣을 수 있다
		this.address = address;
	}
	//비밀번호는 getter만 만들기
	public String getPw() {
		return pw;
	}
}
