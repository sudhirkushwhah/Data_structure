package com.datastructure.order;

public class sum_two {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

		for (int i = 0; i < arr.length; i++) {
			for (int j = arr.length - 1; j >= 0; j--) {
				if (arr[i] + arr[j] == 7) {
					System.out.println(arr[i] + " " + arr[j]);
				}
			}
		}

	}

}
