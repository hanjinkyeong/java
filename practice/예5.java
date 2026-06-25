package practice;

import java.util.ArrayList;
import java.util.Scanner;

// 사용자 정의 예외
class DuplicateReservationException extends Exception {
	
	public DuplicateReservationException(String message) {
		super(message);
	}
}

// 부모 클래스
class Person {
	
	protected String name;
	
	public Person(String name) {
		this.name = name;
	}
}

// 환자
class Patient extends Person {
	
	public Patient(String name) {
		super(name);
	}
}

// 의사
class Doctor extends Person {
	
	public Doctor(String name) {
		super(name);
	}
}

// 예약
class Reservation {
	
	private Patient patient;
	private Doctor doctor;
	private String time;
	
	public Reservation(
			Patient patient,
			Doctor doctor,
			String time) {
		
		this.patient = patient;
		this.doctor = doctor;
		this.time = time;
	}
	
	public String getTime() {
		return time;
	}
	
	public String getDoctorName() {
		return doctor.name;
	}
	
	public String getPatientName() {
		return patient.name;
	}
	
	@Override
	public String toString() {
		
		return String.format(
				"환자:%s | 의사:%s | 예약시간:%s",
				patient.name,
				doctor.name,
				time
		);
	}
}

// 병원
class Hospital {
	
	private ArrayList<Reservation> reservations =
			new ArrayList<>();
	
	// 예약
	public void reserve(
			String patientName,
			String doctorName,
			String time)
			throws DuplicateReservationException {
		
		for(Reservation reservation
				: reservations) {
			
			if(reservation.getDoctorName()
					.equals(doctorName)
					&&
					reservation.getTime()
							.equals(time)) {
				
				throw new DuplicateReservationException(
						"해당 시간은 이미 예약되었습니다."
				);
			}
		}
		
		Patient patient =
				new Patient(patientName);
		
		Doctor doctor =
				new Doctor(doctorName);
		
		reservations.add(
				new Reservation(
						patient,
						doctor,
						time
				)
		);
		
		System.out.println(
				"예약 완료"
		);
	}
	
	// 예약 조회
	public void printReservations() {
		
		if(reservations.isEmpty()) {
			
			System.out.println(
					"예약 내역이 없습니다."
			);
			
			return;
		}
		
		for(Reservation reservation
				: reservations) {
			
			System.out.println(
					reservation
			);
		}
	}
	
	// 예약 취소
	public void cancelReservation(
			String patientName,
			String time) {
		
		Reservation target = null;
		
		for(Reservation reservation
				: reservations) {
			
			if(reservation.getPatientName()
					.equals(patientName)
					&&
					reservation.getTime()
							.equals(time)) {
				
				target = reservation;
				break;
			}
		}
		
		if(target == null) {
			
			System.out.println(
					"해당 예약이 존재하지 않습니다."
			);
			
			return;
		}
		
		reservations.remove(target);
		
		System.out.println(
				"예약 취소 완료"
		);
	}
}

// 메인
public class 예5 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		Hospital hospital =
				new Hospital();
		
		while(true) {
			
			System.out.println();
			System.out.println(
					"===== 병원 예약 시스템 ====="
			);
			
			System.out.println(
					"1. 예약"
			);
			
			System.out.println(
					"2. 예약 조회"
			);
			
			System.out.println(
					"3. 예약 취소"
			);
			
			System.out.println(
					"4. 종료"
			);
			
			System.out.print(
					"선택 : "
			);
			
			int menu = sc.nextInt();
			sc.nextLine();
			
			switch(menu) {
				
				case 1:
					
					System.out.print(
							"환자 이름 : "
					);
					
					String patient =
							sc.nextLine();
					
					System.out.print(
							"의사 이름 : "
					);
					
					String doctor =
							sc.nextLine();
					
					System.out.print(
							"예약 시간 : "
					);
					
					String time =
							sc.nextLine();
					
					try {
						
						hospital.reserve(
								patient,
								doctor,
								time
						);
						
					} catch
					(DuplicateReservationException e) {
						
						System.out.println(
								e.getMessage()
						);
					}
					
					break;
				
				case 2:
					
					hospital.printReservations();
					break;
				
				case 3:
					
					System.out.print(
							"환자 이름 : "
					);
					
					patient =
							sc.nextLine();
					
					System.out.print(
							"예약 시간 : "
					);
					
					time =
							sc.nextLine();
					
					hospital.cancelReservation(
							patient,
							time
					);
					
					break;
				
				case 4:
					
					System.out.println(
							"프로그램 종료"
					);
					
					sc.close();
					
					return;
				
				default:
					
					System.out.println(
							"잘못된 메뉴입니다."
					);
			}
		}
	}
}


