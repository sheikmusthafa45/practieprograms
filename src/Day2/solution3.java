package Day2;

import java.util.Arrays;

public class solution3 {
	public static void findClosesetSum(int[] arr, int x) {
		Arrays.sort(arr);//sort first
		for(int i=0; i<arr.length-2; i++) {
			int left=i+1;
			int right=arr.length-1;



			while(left<right) {
				int sum = arr[i] +arr[left]+ arr[right];
				if(sum==0) {
					System.out.println("Triplet:" + arr[i] + "," + arr[left] + "," + arr[right]);
					left++;
					right--;
				}

				else if(sum<0) left++;
				else right--;

			}


		}

	}
	
	
	public static void main(String[] args) {
		int[] arr3= {0, -1, 2, -3, 1};
		solution3.findClosesetSum(arr3, 0);
	}
}