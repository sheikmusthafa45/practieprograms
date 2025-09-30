package BinarySearchHandsOn;

import java.util.Arrays;

public class RotatedSearch {
	
	public static int search(int[] arr, int target) {
		int left = 0;
		int right = arr.length-1;
		while(left<=right) {
			//find middle point
			int mid = left+(right-left)/2;
			//found target
			if(arr[mid]==target) {
				return mid;
				
			}
			//left half is sorted
			if(arr[left]<=arr[mid]) {
				//checks if target lies in left half
				if(arr[left]<=target && target<arr[mid]) {
					right=mid-1;//search left
					
				}else {
					left=mid+1;//search right
				}
			}
			//right half is sorted
			else {
				//check if target lies in right half
				if(arr[mid]< target && target <=arr[right]) {
					left=mid+1;//searcg right
				}else {
					right=mid-1;//search left
				}
			}
		}
		return -1;//not found
		
	}
	public static void main(String[] args) {
		int[] arr1 = {4, 5, 6, 7, 0, 1, 2};
		int target1=4;
		int[] arr2= {3, 4, 5, 1, 2};
		int target2=4;
		//test first array
		System.out.println("Array 1: " + Arrays.toString(arr1));
		System.out.println("Target "+ target1  + "found at index:" + search(arr1, target1));
		//test second array
		System.out.println("\nArray 2:" + Arrays.toString(arr2));
		System.out.println("Target"+ target2+ "found at index:" + search(arr2,target2));
	}
	//timecomplexityO(logn)

}
