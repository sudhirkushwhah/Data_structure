package com.datastructure.order;

public class Binary_search {
	public static int search(int arr[], int size, int key) {
		int start = 0;
		int end = size - 1;

		while (start <= end) {
			int mid = (start + end) / 2;
			if (arr[mid] == key) {
				return mid;
			}
			if (arr[mid] > key) {
				end = mid - 1;
			}
			start = mid + 1;
		}
		return -1;
	}

	public static void main(String[] args) {
		int even[] = { 45, 23, 86, 95, 75, 96, 35, 26, 89, 26 };
		int index = search(even, 10, 89);
		System.out.println("number found that is : " + index);

	}

}
