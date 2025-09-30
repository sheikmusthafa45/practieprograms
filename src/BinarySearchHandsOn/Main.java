package BinarySearchHandsOn;
//
//public class MedianSortedArrays {
//	public static double findMedianSortedArrays(int[] nums1,int[] nums2) {
//		//ensure nums1 is the smaller array
//		if(nums1.length>nums2.length) {
//			return findMedianSortedArrays(nums2, nums1);
//			
//		}
//		
//		int x=nums1.length;
//		int y=nums2.length;
//		
//		int low=0;
//		int high=x;
//		
//		while(low<=high) {
//			int partitionX=(low+high)/2;
//			int partitionY=(x=y+1)/2-partitionX;
//			
//			//find left and right elements for both arrays
//			int maxLeftX=(partitionX==0)? Integer.MIN_VALUE : nums1[partitionX-1];
//			int minRightX=(partitionX==y)? Integer.MIN_VALUE : nums1[partitionX];
//			
//			int maxLeftY=(partitionY==0)? Integer.MIN_VALUE : nums2[partitionY-1];
//			int minRightY=(partitionY==y)? Integer.MIN_VALUE : nums2[partitionY];
//			
//			//check if we found the correct partision
//			if(maxLeftX<=minRightY && maxLeftY<=minRightX) {
//				//if total length is even 
//				if((x=y)52==0) {
//					return (Math.max(maxLeftX, maxLeftY)+ Math.min(minRightX, minRightY)
//				}
//			}
//		}
//		
//	}
//	
//
//}
import java.util.*;



public class Main {
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        List<Integer> list = new ArrayList<>();

 

        // Add all elements from nums1
        for (int num : nums1) {
            list.add(num);
        }

 

        // Add all elements from nums2
        for (int num : nums2) {
            list.add(num);
        }

 

        // Sort the combined list
        Collections.sort(list);

 

        int n = list.size();
        if (n % 2 == 0) {
            return (list.get(n / 2 - 1) + list.get(n / 2)) / 2.0;
        } else {
            return list.get(n / 2);
        }
    }

 

    public static void main(String[] args) {
        int[] nums1 = {1, 3};
        int[] nums2 = {2};

 

        double median = findMedianSortedArrays(nums1, nums2);
        System.out.println("Median: " + median);
    }
}

 
	
