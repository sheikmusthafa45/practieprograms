package BinarySearchHandsOn;

import java.util.Arrays;

public class MinimumElement {
	static int findMin(int[] arr) {
		int left=0;
		int right=arr.length-1;
		while(left<right) {
			int mid=left+(right-left)/2;
			//if mid element > right element 
			//minimum is in right half
			if(arr[mid]>arr[right]) {
				left=mid+1;
				
			}
			//if mid element <=right element
			//minimum is in left half or at mid
			else {
				right=mid;
				
			}
		}
		return arr[left];
	}
	
	
	
	public static void main(String[] args) {
		//test cases
		int[][] testArrays= {
				{4, 5, 6, 7, 0, 1, 2},
				{3, 4, 5, 1, 2},
				{11, 13, 15, 17},
				{2, 1},
				{5}
		};
		//test all arrays
		for(int[] arr : testArrays) {
			System.out.println("Arrays:" + Arrays.toString(arr));
			System.out.println("Minimum:" + findMin(arr));
			System.out.println();
		}
	}

}
