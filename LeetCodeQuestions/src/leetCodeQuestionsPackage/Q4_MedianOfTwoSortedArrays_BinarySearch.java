package leetCodeQuestionsPackage;

public class Q4_MedianOfTwoSortedArrays_BinarySearch {

	public static void main(String[] args) {
//		int[] array1 = new int[] { 1, 2,3,4,5,6,7,8,9};
//		int[] array2 = new int[] { 4};
		
		int[] array1 = new int[] { 1, 2,3,4,5,6,7,8,9,10};
		int[] array2 = new int[] { 21,22,23,24,25,26};

		double median = findMedianSortedArrays(array1, array2);

		System.out.println("Median: " + median);
	}

	private static double findMedianSortedArrays(int[] array1, int[] array2) {
		int[] smallerArray, biggerArray;
		if (array1.length <= array2.length) {
			smallerArray = array1;
			biggerArray = array2;
		} else {
			smallerArray = array2;
			biggerArray = array1;
		}
		
		int totalLength = smallerArray.length + biggerArray.length;
		int leftPartLength = totalLength % 2 == 0 ? totalLength / 2 : (totalLength/2) + 1;
		
		int left = 0, right = smallerArray.length - 1;
		
		int biggerArrayLeftPartitionMaxIndex = -1, smallerArrayLeftPartitionMaxIndex = -1;
		
		while (left <= right) {
			int mid = (left + right) / 2;
			
			int lengthFromSmallerArray = mid + 1;
			int lengthFromBiggerArray = leftPartLength - lengthFromSmallerArray;
			int biggerArrayMaxIndex = lengthFromBiggerArray - 1;
			
			if (biggerArrayMaxIndex + 1 < biggerArray.length && smallerArray[mid] > biggerArray[biggerArrayMaxIndex + 1]) {
				right = mid - 1;
			} else if (mid+1 < smallerArray.length && biggerArray[biggerArrayMaxIndex] > smallerArray[mid + 1]) {
				left = mid + 1;
			} else {
				biggerArrayLeftPartitionMaxIndex = biggerArrayMaxIndex;
				smallerArrayLeftPartitionMaxIndex = mid;
				break;
			}	
			
		}
		
		if (biggerArrayLeftPartitionMaxIndex == -1 && smallerArrayLeftPartitionMaxIndex == -1) {
			if (right < 0) {
				biggerArrayLeftPartitionMaxIndex = leftPartLength - 1;
			} else {
				smallerArrayLeftPartitionMaxIndex = smallerArray.length - 1;
				biggerArrayLeftPartitionMaxIndex = leftPartLength - smallerArray.length - 1;
			}
		}
		
		// Now left partition is created
		
		System.out.println("smallerArrayLeftPartitionMaxIndex: " + smallerArrayLeftPartitionMaxIndex);
		System.out.println("biggerArrayLeftPartitionMaxIndex: " + biggerArrayLeftPartitionMaxIndex);
		
		double median1;
		
		if (smallerArrayLeftPartitionMaxIndex == -1) {
			median1 = biggerArray[biggerArrayLeftPartitionMaxIndex];
		} else if (biggerArrayLeftPartitionMaxIndex == -1) {
			median1 = smallerArray[smallerArrayLeftPartitionMaxIndex];
		} else {
			median1 = Math.max(biggerArray[biggerArrayLeftPartitionMaxIndex], smallerArray[smallerArrayLeftPartitionMaxIndex]);
		}
		
		if (totalLength % 2 != 0) {
			return median1;
		}
		
		double median2;
		if (smallerArrayLeftPartitionMaxIndex + 1 >= smallerArray.length) {
			median2 = biggerArray[biggerArrayLeftPartitionMaxIndex + 1];
		} else if (biggerArrayLeftPartitionMaxIndex + 1 >= biggerArray.length) {
			median2 = smallerArray[smallerArrayLeftPartitionMaxIndex + 1];
		} else {
			median2 = Math.min(smallerArray[smallerArrayLeftPartitionMaxIndex + 1], biggerArray[biggerArrayLeftPartitionMaxIndex + 1]);
		}
		
		return (median1 + median2)/2;
		
	}

}
