package practice.practice.chapter13_Collection.user;

import java.util.*;

public class User_method {
	
	Scanner scan = new Scanner(System.in);
	
	//유저등록 리스트
	List<User> userList = new ArrayList<>(); //리스트는 전역 범위에 만들어야한다
	
	// 메뉴를 출력
	public void printMenu(){ //void = 리턴타입 ()내용물 = 파라미터 타입
		System.out.println();
		System.out.println("""
				===유저 관리 프로그램===
				1. 유저정보 등록
				2. 유저정보 조회
				3. 전체정보 조회
				0. 종료
				""");
		System.out.print("-> 메뉴의 번호: ");
		
	}
	// 1. 유저 등록
	public void createUser() {
		System.out.println();
		System.out.println("유저 정보를 등록합니다.");
		
		//유저 정보 입력
		System.out.print("-> 아이디: ");
		String id = scan.nextLine();
		System.out.print("-> 비밀번호: ");
		String pw = scan.nextLine();
		System.out.print("-> 이름: ");
		String name = scan.nextLine();
		System.out.print("-> 핸드폰 번호: ");
		String phone = scan.nextLine();
		System.out.print("-> 주소: ");
		String address = scan.nextLine();
		
		//유저 정보 저장
		User user = new User(id,pw,name,phone,address);
		
		//id가 중복되는지 체크(중복되면 저장안되게)
		for(User u : userList){
			if(u.getId().equals(id)){
				System.out.println("[등록 실패] 존재하는 ID입니다.");
				return; //저장할 수 없게한다 (break는 if조건문만 깨고 나옴)
			}//else쓰지 않아도 유저리스트에 저장됨
		}
		
		//유저 리스트 저장(을 해야 날라가지 않고 저장됨)
		userList.add(user);
		System.out.println("[등록 성공] 유저를 등록합니다.");
		
//		for(User u : userList){ //반복문 내부에서만 User를 u라고 하겠다
//			System.out.println(u);
//		}
	}
	// 2. 유저 조회
	public void selectUser() {
		
		System.out.println();
		
		if(userList.isEmpty()){
			System.out.println("[조회 실패] 등록된 유저가 없습니다.");
			return; //메서드 종료
		}
		System.out.println("유저 정보를 조회합니다.");
		System.out.print("-> 조회할 아이디: ");
		String searchId = scan.nextLine();
		for(User u : userList){
			//	입력한 id와 일치하는 유저가 있을 경우
			if(u.getId().equals(searchId)){
				System.out.print("-> 비밀번호: ");
				String checkPw = scan.nextLine();
				
				//비밀번호가 일치할 경우, 유저 정보 출력
				if(u.getPw().equals(checkPw)){
					System.out.println("[조회 성공] 유지정보를 출력합니다.");
					System.out.println(u);
				}else{
					System.out.println("[조회 실패] 패스워드가 틀렸습니다.");
				}
				return; //위치 중요
			}
		}
		System.out.println("[조회 실패] 회원이 존재하지 않습니다.");
	}
	// 3. 전체 유저 조회
	public void selectAll(){
		
		System.out.println();
		if(userList.isEmpty()){
			System.out.println("[조회 실패] 등록된 유저가 없습니다.");
			return; //메서드 종료
		}
		System.out.println("전체 정보를 조회합니다.");
		
		// 이름 기준 오름차순
		//익명 클래스 comparator 사용
		Collections.sort(userList, new Comparator<User>() { //new 다음 자동완성
			@Override
			public int compare(User o1, User o2) {
				return o1.getName().compareTo(o2.getName()); //return값 비교로 오름차순으로 나오게 작성(compareTo)
				// return o2.getName().compareTo(o1.getName()); //역순 출력
			}
		});
		//->람다식으로
		//userList.sort((o1, o2) -> o1.getName().compareTo(o2.getName()));
		
		//전체 출력
		for(User u : userList){ //반복문 내부에서만 User를 u라고 하겠다
			System.out.println(u);
		}
		
		//비밀번호 변경기능, 전화번호 하이픈 있는지 확인하는 기능, 이름을 기준으로 조회한다면 동명이인이 나올 수 있으니 서로 다른 정보를 조회
		//할 수 있도록 기능, 아이디 중복 컬렉션 Set구조로 하면 알아서 저장안함, treeset은 정렬도 한꺼번에 하니 연습해보세요
		//이름의 내림차순, 오름차순으로 동명이인이 나왔을 경우 다른 기준으로 정렬하는 방법으로 만들기
		//이거 다 할 수 있으면 시험봐도됨
		//다혜 풀이
		/*
		List<String> nameList = new ArrayList<>();
		for(User u : userList){
			nameList.add(u.getName());
		}
		Collections.sort(nameList);
		
		for(String name : nameList){
			for(User u : userList){
				if(u.getName().equals(name)){
					System.out.println(u);
				}
			}
		}*/
	}
	
	//진짜 중요한거 -> 정렬 = 출력 전에 한 줄 넣는다
}
