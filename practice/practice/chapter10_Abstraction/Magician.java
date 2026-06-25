package practice.practice.chapter10_Abstraction;

//마법사
public class Magician extends Novice implements Skill {
	
	public Magician(String name, int strength, int dexterity, int intelligence) {
		super(name, strength, dexterity, intelligence);
	}
	
	@Override
	public void attack() {
		System.out.println("마법 뾰로롱");
	}
	
	@Override
	public String getJob() {
		return "마법사";
	}
	
	@Override
	public void skill() {
		System.out.println("지팡이 휘두르기");
	}
}
