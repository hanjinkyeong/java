package practice;

import java.util.ArrayList;
import java.util.Scanner;

// 추상 클래스
abstract class Employee {
	
	protected int empNo;
	protected String name;
	
	public Employee(int empNo, String name) {
		this.empNo = empNo;
		this.name = name;
	}
	
	// 자식이 반드시 구현
	public abstract int calculateSalary();
	
	@Override
	public String toString() {
		return String.format(
				"사번:%d | 이름:%s | 급여:%,d원",
				empNo,
				name,
				calculateSalary()
		);
	}
}

// 관리자
class Manager extends Employee {
	
	private int baseSalary;
	private int bonus;
	
	public Manager(int empNo,
				   String name,
				   int baseSalary,
				   int bonus) {
		
		super(empNo, name);
		this.baseSalary = baseSalary;
		this.bonus = bonus;
	}
	
	@Override
	public int calculateSalary() {
		return baseSalary + bonus;
	}
}

// 아르바이트 직원
class PartTimeEmployee extends Employee {
	
	private int hourlyPay;
	private int workHour;
	
	public PartTimeEmployee(int empNo,
							String name,
							int hourlyPay,
							int workHour) {
		
		super(empNo, name);
		this.hourlyPay = hourlyPay;
		this.workHour = workHour;
	}
	
	@Override
	public int calculateSalary() {
		return hourlyPay * workHour;
	}
}

// 직원 관리
class Company {
	
	private ArrayList<Employee> employees =
			new ArrayList<>();
	
	// 직원 등록
	public void addEmployee(Employee employee) {
		
		employees.add(employee);
		
		System.out.println("직원 등록 완료");
	}
	
	// 전체 조회
	public void printEmployees() {
		
		if(employees.isEmpty()) {
			
			System.out.println("등록된 직원이 없습니다.");
			return;
		}
		
		for(Employee employee : employees) {
			
			System.out.println(employee);
		}
	}
	
	// 총 급여
	public void printTotalSalary() {
		
		int total = 0;
		
		for(Employee employee : employees) {
			
			total += employee.calculateSalary();
		}
		
		System.out.printf(
				"전체 급여 합계 : %,d원%n",
				total
		);
	}
}

// 메인
public class 예3 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		Company company = new Company();
		
		while(true) {
			
			System.out.println();
			System.out.println("===== 직원 관리 시스템 =====");
			System.out.println("1. 직원 등록");
			System.out.println("2. 직원 조회");
			System.out.println("3. 전체 급여 조회");
			System.out.println("4. 종료");
			System.out.print("선택 : ");
			
			int menu = sc.nextInt();
			
			switch(menu) {
				
				case 1:
					
					System.out.println("1. 관리자");
					System.out.println("2. 아르바이트");
					System.out.print("선택 : ");
					
					int type = sc.nextInt();
					
					System.out.print("사번 : ");
					int empNo = sc.nextInt();
					
					System.out.print("이름 : ");
					String name = sc.next();
					
					if(type == 1) {
						
						System.out.print("기본급 : ");
						int salary = sc.nextInt();
						
						System.out.print("보너스 : ");
						int bonus = sc.nextInt();
						
						company.addEmployee(
								new Manager(
										empNo,
										name,
										salary,
										bonus
								)
						);
						
					} else {
						
						System.out.print("시급 : ");
						int hourlyPay = sc.nextInt();
						
						System.out.print("근무시간 : ");
						int workHour = sc.nextInt();
						
						company.addEmployee(
								new PartTimeEmployee(
										empNo,
										name,
										hourlyPay,
										workHour
								)
						);
					}
					
					break;
				
				case 2:
					
					company.printEmployees();
					break;
				
				case 3:
					
					company.printTotalSalary();
					break;
				
				case 4:
					
					System.out.println("프로그램 종료");
					sc.close();
					return;
				
				default:
					
					System.out.println("잘못된 메뉴입니다.");
			}
		}
	}
}

