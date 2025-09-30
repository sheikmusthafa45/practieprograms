package Day2;
//using two pointers

public class solution1 {
	public static void findClosesetPair(int[] arr1, int[] arr2, int x) {
		
		int left = 0;
		int right = arr2.length-1;
		int minDiff = Integer.MAX_VALUE;
		int res1=0, res2=0;
		while(left<arr1.length && right>=0) {
			int sum = arr1[left]+ arr2[right];
			int diff = Math.abs(sum-x);
			//update if curr diff is smaller
			if(diff<minDiff) {
				minDiff = diff;
				res1=arr1[left];
				res2=arr2[right];
				
			}
			if(sum<x)left++;
			else right--;
			
		}
		System.out.println("Closest pair:" + res1 + "," + res2);
	}
	public static void main(String[] args) {
		int[] arr1 = {1, 4, 5, 7};
		int[] arr2 = {10, 20, 30, 40};
		solution1.findClosesetPair(arr1, arr2, 32);
		
		}
		
	}


