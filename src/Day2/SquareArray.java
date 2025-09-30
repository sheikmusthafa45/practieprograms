package Day2;

import java.util.Arrays;
import java.util.PriorityQueue;

public class SquareArray {
	//iterative
	
	public static int[] iterativeSquare(int[] arr) {
		int[] result = new int[arr.length];
		
		for (int i =0; i< arr.length; i++) {
			result[i] = arr[i]* arr[i];
			
			
		}
		Arrays.sort(result);
		return result;
	}
	//sortting
	public static int[] SortingSquare(int[] arr) {
		return Arrays.stream(arr).map(x -> x * x).sorted().toArray();
		
	}
	
	//two pointers
	public static int[] twoPointersSquare(int[] arr) {
		int n = arr.length;
		int[] result = new int[n];
		int left = 0, right = n-1;
		int index = n-1;
		while(left<=right) {
			int leftSq=arr[left] * arr[left];
			int rightSq = arr[right]* arr[right];
			if(leftSq>rightSq) {
				result[index]=leftSq;
				left++;
				
			}else {
				result[index] = rightSq;
				right--;
			}
			index--;
		}
		return result;
	}
	// merge sort
	public static int[] mergeSquare(int[] arr) {
		int n= arr.length;
		int[] result = new int[n];
		int pos =0;
		while(pos<n&&arr[pos]<0)pos++;
		int neg = pos-1;
		int index =0;
		while(neg >=0&& pos<n) {
			if(arr[neg]*arr[neg]<arr[pos]*arr[pos]) {
				result[index++] = arr[neg]*arr[neg];
				neg--;
				
				}else {
					result[index++]=arr[pos]*arr[pos];
					pos++;
				}
			}
		while(neg>=0) result[index++]=arr[neg]*arr[neg--];
		while(pos<n) result[index++]=arr[pos]*arr[pos++];
		
		return result;
	}

	
	
	//priority queue
	public static int[] priorityqueueSquare(int[] arr) {
		PriorityQueue<Integer>pq = new PriorityQueue<>();
		int[] result= new int[arr.length];
		for(int num:arr) {
			pq.offer(num*num);
			
		}
		for(int i=0; i< arr.length;i++) {
			result[i]=pq.poll();
		}
		return result;
		}
	
	
public static void main(String[] args) {
	int[] arr = {-2, -1, 1, 2, 3, 4, 5};
	int[] result1 = iterativeSquare(arr);
	System.out.println(Arrays.toString(result1));
	int[] result2 = SortingSquare(arr);
	System.out.println(Arrays.toString(result2));
	int[] result3 = twoPointersSquare(arr);
	System.out.println(Arrays.toString(result3));
	int[] result4 = mergeSquare(arr);
	System.out.println(Arrays.toString(result4));
	int[] result5= priorityqueueSquare(arr);
	System.out.println(Arrays.toString(result5));
	
	
}
}
