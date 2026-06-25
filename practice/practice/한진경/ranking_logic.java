package practice.practice.한진경;

public class ranking_logic {
	public static void main(String[] args) {
	
	
	int[] arr = {87, 92, 75, 92, 68};
	int[] rank = new int[arr.length];

for (int i = 0; i < arr.length; i++) {
		rank[i] = 1; // 기본 등수는 1등
		for (int j = 0; j < arr.length; j++) {
			if (arr[i] < arr[j]) {
				rank[i]++;
			}
		}
	}

for (int i = 0; i < arr.length; i++) {
		System.out.println(arr[i] + " -> " + rank[i] + "등");
	}
}}
