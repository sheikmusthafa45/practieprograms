package Day2;

import java.util.Arrays;

public class solution2 {
	public static void findClosesetSum(int[] arr, int x) {
	  Arrays.sort(arr);//sort first
	  
		int left = 0;
		int right = arr.length-1;
		int minDiff = Integer.MAX_VALUE;
		int res1=0, res2=0;
		while(left<right) {
			int sum = arr[left]+ arr[right];
			int diff = Math.abs(sum-x);
			//update if curr diff is smaller
			if(diff<minDiff) {
				minDiff = diff;
				res1=arr[left];
				res2=arr[right];
				
			}
			if(sum<x)left++;
			else right--;
			
		}
		System.out.println("Closest pair:" + res1 + "," + res2);
	}
	public static void main(String[] args) {
		int[] arr = {1, 4, 45, 6, 10,8};
		
		solution2.findClosesetSum(arr, 16);
		
		}
		
	}
//time comp O(nlogn)
