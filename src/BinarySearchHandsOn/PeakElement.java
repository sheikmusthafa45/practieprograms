package BinarySearchHandsOn;

import java.util.Arrays;

public class PeakElement {
	public static int findPeak(int[] arr) {
		int left=0;
		int right=arr.length-1;
		
		while(left<=right) {
			//find middle point
			int mid = left + (right-left)/2;
			//check if mid is peak
			if(mid ==0 || arr [mid] >=arr[mid-1] && (mid==arr.length-1 || arr[mid] >=arr[mid+1])) {
				return mid;

			}
			//if left neighbor is greater ,peak is in left half
			else if(mid>0  && arr[mid-1]> arr[mid]) {
				
				right=mid-1;
			}
			//if right neighbor is greater peak is in right half
			else{
				
				left=mid+1;
			}
		}
		return-1;
	}

	public static void main(String[] args) {
		int[] arr1= {1, 3, 20, 4, 1, 0};
		int[] arr2= {5, 10, 20, 15};
		int[] arr3= {10, 20, 15, 2, 23, 90, 67};

		//test arrays

				testArray(arr1);
				testArray(arr2);
				testArray(arr3);

	}

	public static void testArray(int[] arr) {
		System.out.println("Array:" + Arrays.toString(arr));
		int peakIndex=findPeak(arr);
		if(peakIndex!=-1) {
			System.out.println("Peak Element: " + arr[peakIndex]);
			System.out.println("Peak Index:" +  peakIndex);
		}
		System.out.println();
	}
}
//time complexityO(logn)