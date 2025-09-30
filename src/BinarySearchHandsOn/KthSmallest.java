package BinarySearchHandsOn;

public class KthSmallest {
	public static int findKthSmallest(int[][] matrix, int k) {
		
		int n=matrix.length;
		//search range
		int left=matrix[0][0];
		int right=matrix[n-1][n-1];
		
		while(left<right) {
			int mid=left+(right-left)/2;
			int count=0;
			//count elements <=mid
			for(int i=0; i<n; i++) {
				int j=n-1;
				while(j>=0 && matrix[i][j]>mid) j--;
				count+=(j+1);
			}
		//adjust  search range
			if(count<k)left=mid+1;
			else right=mid;
		}
		return left;
		
	}
	 public static void main(String[] args) {
		int[][] matrix= {
				{1, 5, 9},
				{10, 11, 13},
				{12, 13, 15}
		};
		
		//test different k values
		for(int k=1; k<=9; k++) {
			System.out.println("k=" + k + ", kth smallest ="+ findKthSmallest(matrix,k));
			
	}

}
}
//O(logn)