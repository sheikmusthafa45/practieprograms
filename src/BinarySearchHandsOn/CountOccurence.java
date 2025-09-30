package BinarySearchHandsOn;

public class CountOccurence {
	
	//find first occurence of target
	
public static int findFirstOccurence(int[] arr, int target) {
	int left=0;
	int right=arr.length-1;
	int first=-1;
	
	while(left<=right) {
		int mid=left+(right-left)/2;
		
		if(arr[mid]==target) {
			first=mid;//potential first occurence
			right=mid-1;//continue searching in left half
		}else if(arr[mid]<target) {
			left=mid+1;
			
		}else {
			right=mid-1;
			
		}
		
	}
	return first;
}

//find last occurence of target
public static int findLastOccurence(int[] arr, int target) {
	
	int left=0;
	int right=arr.length-1;
	int last=-1;
	
	while(left<=right) {
		int mid=left+(right-left)/2;
		if(arr[mid]==target) {
			last=mid;//potential last occurence
			left=mid+1;//continue searching to right half
			
		}else {
			right=mid-1;
			
		}
	}
	return last;
	
}

//count total occurences
public static int countOccurence(int[] arr, int target) {
	int first=findFirstOccurence(arr,target);
	//if element not found 
	if(first==-1) {
		return 0;
		
	}
	int last=findLastOccurence(arr, target);
	//return count
	return last -first +1;
	
}



public static void main(String[] args) {
	int[] arr = {1, 2, 2, 2, 2, 3, 4, 7, 8, 8};
	int target = 2;
	int count=countOccurence(arr, target);
	System.out.println("Numbers "+ target + "appears"+ count + "times");
	//out[ut numbers 2 appaers 4 times O(logn)
		
}
}
