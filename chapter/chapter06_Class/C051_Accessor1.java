package chapter.chapter06_Class;

/*
	[ 접근지정자 (=접근제어자) ]
	+ accessor 메서드(private 변수에 접근하기 위한 메서드 패턴)
	
	- private 변수는 외부에서 직접 접근이 불가능하기 때문에
	getter / setter 메서드를 통해 접근하도록 한다.
 */

class UserTest{
	//public 변수 (외부 접근 가능)
	public String id = "hong"; //public -> 어디에서나 부를 수 있음
	
	//private 변수 (외부 직접 접근 불가능)
	private String pw = "1111"; //private -> 변수 생성된 클래스 내에서만 사용가능
	
	//getter (값 조회 - 읽기 허용)
	public String getPw(){
		return this.pw;
	}
	
	//setter (값 변경- 수정 허용)
	public void setPw(String pw){
		if(pw.length()>=4){
			this.pw = pw;
			System.out.println("비밀번호 변경 성공!");
		}else{
			System.out.println("비밀번호는 4자 이상이여야 합니다.");
		}
		
	}
}
public class C051_Accessor1 {
	public static void main(String[] args) {
		UserTest user = new UserTest();
		System.out.println("id: " + user.id);
		
		//	private 변수는 직접 접근 불가
//		System.out.println("pw: " + user.pw);
	
		//	getter 사용
		System.out.println("pw: " + user.getPw());
		
		System.out.println("===변경 전===");
		System.out.println("pw: " + user.getPw());
		
		System.out.println("===변경 시도===");
		//setter 사용
		user.setPw("12");//실패
		user.setPw("1234");//성공
		System.out.println("===변경 후===");
		System.out.println("pw: "+user.getPw());
		
	/*	Scanner scan = new Scanner(System.in);
		System.out.println("변경 할 비밀번호: ");
		int a = scan.nextInt();
		user.setPw(a);*/
		
	}
}
