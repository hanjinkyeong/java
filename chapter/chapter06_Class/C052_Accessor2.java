package chapter.chapter06_Class;

class Score {
	private int point;
	
	Score(int point){ setPoint(point); } //()가 붙으면 다 메서드
	
	public int getPoint(){return point;}
	
	public void setPoint(int point){
		if (point >= 0 && point <=100){ //0<=point<=100 안됨
			this.point = point;
		}
	}
	void showInfo(){
		System.out.println("점수: " + point);
	}
	
}



public class C052_Accessor2 {
	public static void main(String[] args) {
		Score s = new Score(90);
		s.showInfo();
		
		s.setPoint(150); //잘못된 값, 무시됨
		s.showInfo(); //90으로 나옴
		
		s.setPoint(75); //정상 값
		s.showInfo(); //75로 변경됨
		
		System.out.println("현재 점수: " + s.getPoint()); //75점
	}
}
