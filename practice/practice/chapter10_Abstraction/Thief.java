package practice.practice.chapter10_Abstraction;

//도적
public class Thief extends Novice implements Skill {
	public Thief(String name, int strength, int dexterity, int intelligence) {
		super(name, strength, dexterity, intelligence);
	}
	
	@Override
	public void attack() {
		System.out.println("지갑 훔치기");
	}
	
	@Override
	public String getJob() {
		return "도적";
	}
	
	@Override
	public void skill() {
		System.out.println("눈보다 빠른 손");
	}
}
