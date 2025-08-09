package com.datastructure.order;

public class Duplicate_element {

	public static void main(String[] args) {
		int arr[] = { 48, 56, 25, 36, 86, 95, 42, 25, 63 };

		for (int i = 0; i <= arr.length; i++) {
			for (int j = i + 1; j <= arr.length - 1; j++) {
				if (arr[i] == arr[j]) {
					System.out.println("Duplicate element found : " + arr[j]);
				}

			}
		}

	}
}
