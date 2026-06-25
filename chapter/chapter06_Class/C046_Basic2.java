package chapter.chapter06_Class;

class Human {
	int age;
	String name;
	String[] add; //주소 배열
	void intro(){
		System.out.println("안녕, 나는 "+age+"살 "+name+"이야.");
	}
	void birthday(){
		age++;
		System.out.println(name+"의 나이가 한 살 증가했습니다.");
	}
	void address(){
		add = new String[]{"경산","대구"};
	}
	void address(int index){
		System.out.println(name + "의 주소: " + add[index]);
	}


public static class C046_Basic2 {
	public static void main(String[] args) {
		
		Human kim = new Human();
		kim.name = "김도건";
		kim.age = 27;
		kim.intro();
		kim.birthday();
		kim.intro();
		kim.address();
		kim.address(0);
		
	
		
		
		Human han = new Human();
		han.name = "한진경";
		han.age = 30;
		han.intro();
		han.birthday();
		han.intro();
		han.address();
		han.address(1);
		
	}
}}

