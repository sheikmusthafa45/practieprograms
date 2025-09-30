package BinarySearchHandsOn;

import java.util.Arrays;

public class BinarySearch {

	
	//fibd first occurance
	public static int firstOccurence(int[] arr, int x) {
		int left=0;
		int right=arr.length-1;
		int result=-1;
		while(left <=right) {
			int mid= left+(right-left)/2;
			//if found look left half
			if(arr[mid]==x) {
				result=mid;
				right=mid-1;
			}
			//of x is smaller look in left half 
			else if(arr[mid]>x) {
				right=mid-1;
			}
			//if x is larger, look in right half
			else {
				left=mid+1;
				
			}
		}
		return result;
		
	}
	//find last occurence
	public static int lastOccurence(int[] arr, int x) {
		int left=0;
		int right=arr.length-1;
		int result=-1;
		while(left <=right) {
			int mid= left+(right-left)/2;
			//if found look right half
			if(arr[mid]==x) {
				result=mid;
				right=mid+1;
			}
			//of x is smaller look in left half 
			else if(arr[mid]>x) {
				right=mid-1;
			}
			//if x is larger, look in right half
			else {
				left=mid+1;
				
			}
		}
		return result;
		
}
	public static void main(String[] args) {
		int[] arr = {1, 2, 2, 2, 2, 3, 4, 7, 8, 8};
		int x=2;
		int first=firstOccurence(arr,x);
		int last=lastOccurence(arr,x);
		
	System.out.println(" Arrays: "+ Arrays.toString(arr));
	System.out.println("Element:" + x);
	System.out.println("First Occurence: " + first);
    System.out.println("Last Occurence: " + last);		
    System.out.println("Count :" + (last-first+1));
		
		
		
		
		
//		time complexity O(logn)
		
		
	}
	
}
