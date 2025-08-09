package com.datastructure.order;

public class Target_Sum_SlidingWindow {

	public static void main(String[] args) {
		int arr[] = {3,4,7,9,11,13};
		int target =20;
		
		
		for(int i=0;i<=arr.length;i++) {
			for(int j=arr.length-1;j>=0;j--) {
				if (arr[i]+arr[j] == target) {
					System.out.println(arr[i] +" "+ arr[j]);
				}
			}
		}

	}

}
