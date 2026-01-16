package h3;

public class H3_main {
	 public static void main(String[] args) {
		 int[] a = {5, 2, 10, 1, 3};
		 int[] sorted = mergeSort(a);
		 
		 for (int i = 0; i < sorted.length; i++) {
			 System.out.println(sorted[i] + " ");
		 }
	 }

	 public static int[] mergeSort(int[] array) {
		 if (array.length <= 1) {
			 return array;
			 
		 }
	 
		 int mid = array.length / 2;
		 
		 int[] left = new int[mid];
		 int[] right = new int[array.length - mid];

		 for (int i = 0; i < mid; i++) {
			 left[i] = array[i];
		 }
	 
		 for (int i = mid; i < array.length; i++) {
			  right[i - mid] = array[i];
		 }
		 
		 left = mergeSort(left);
		 right = mergeSort(right);
		 
		 return merge(left, right);
	 
	 }
	 
	 private static int[] merge(int[] left, int[] right) {
		 int[] result = new int[left.length + right.length];
	 
	 
		 int i = 0;
		 int j = 0;
		 int k = 0;
		 
		 while (i < left.length && j < right.length) {
			 if (left[i] <= right[j]) {
				 result[k] = left[i];
				 i++;
			 } else {
				 result[k] = right[j];
				 j++;
				  }
			 k++;
		 
		 }
		 
		 while (i < left.length) {
			 result[k] = left[i];
			 i++;
			 k++;
			 
	 }

		 while (j < right.length) {
			 result[k] = right[j];
			 j++;
			 k++;
		 }
		 return result;
		 
	 }



}












