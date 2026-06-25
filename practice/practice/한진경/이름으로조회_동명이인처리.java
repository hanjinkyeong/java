package practice.practice.한진경;

public class 이름으로조회_동명이인처리 {
	/* 메서드 / 핵심: 리스트로 묶는다
					인덱스로 선택하게 한다
					
	public void searchByName(){
		System.out.print("이름 입력: ");
		String name = scan.nextLine();
		
		List<User> result = new ArrayList<>();
		
		for(User u : userList){
			if(u.getName().equals(name)){
				result.add(u);
			}
		}
		
		if(result.isEmpty()){
			System.out.println("없음");
			return;
		}
		
		// 여러명 출력
		for(int i=0; i<result.size(); i++){
			System.out.println(i + " : " + result.get(i));
		}
		
		// 선택해서 상세 조회
		System.out.print("번호 선택: ");
		int index = scan.nextInt();
		scan.nextLine();
		
		System.out.println(result.get(index));
	}*/
}
