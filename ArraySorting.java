import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;

public class ArraySorting {

	public static void main(String[] args) {
		int[] sizes = {50, 500, 1000, 2000, 5000, 10000};	
	    int range = 100000;

	    for (int size : sizes) {
	    	System.out.println("\n--- Array Size: " + size + " ---");

	        int[] original = randArr(size, range);

	        benchmark("Insertion Sort", original.clone(), arr -> insertionSort(arr));	//Times the sort and prints the result
	        benchmark("Heap Sort", original.clone(), arr -> heapSort(arr));
	        benchmark("Merge Sort", original.clone(), arr -> mergeSort(arr));
	        benchmark("Quick Sort", original.clone(), arr -> quickSort(arr));
	        
	        benchmark("Quick Sort (Cutoff 10)", original.clone(), arr -> quickSortCutoff(arr, 10));		//quick sort with the three different cutoff values
	        benchmark("Quick Sort (Cutoff 50)", original.clone(), arr -> quickSortCutoff(arr, 50));
	        benchmark("Quick Sort (Cutoff 200)", original.clone(), arr -> quickSortCutoff(arr, 200));
	    }
	}
	
	public static void insertionSort(int [] arr) {
		
		for(int i = 1; i < arr.length; i++) {		//Start from the second element or index 1 since there's nothing to compare index 0 to		
			int key = arr[i];		//Store the current element to be positioned correctly 
			int j = i - 1;			//Points to the element just before the current one 
			while (j >= 0 && arr[j] > key) {
				arr[j + 1] = arr[j];		//Shifts element one position to the right
				j--;						//Move left to compare the next element
			}
			arr[j + 1] = key;		//Insert the key into the correct sorted position
		}
	}
	
	public static void heapSort(int [] arr) {
		
		int heapSize = arr.length;
		buildMaxHeap(arr, heapSize);		//Converts the array into a max-heap
		
		for(int i = heapSize - 1; i > 0; i--) {
			
			int temp = arr[0];		//Swap max with the last element in the heap
			arr[0] = arr[i];		
			arr[i] = temp;
			
			heapSize--;				//Shrink the heap size
			
			percDown(arr, 0, heapSize);		//Restore max-heap property
		}
	
	}

	public static void mergeSort(int [] arr) {
		
		if(arr == null || arr.length <= 1) return;
		mergeSortHelper(arr, 0, arr.length - 1);
		
	}
	
	public static void quickSort(int [] arr) {
		if(arr == null || arr.length <= 1) return;
		quickSortHelper(arr, 0, arr.length - 1);
	}
	
	public static void quickSortCutoff(int [] arr, int cutoff) {
		if(arr == null || arr.length <= 1) return;
		quickSortCutoffHelper(arr, 0, arr.length - 1, cutoff);
	}
	
	// Utilities
	// =========
	public static int[] randArr(int size, int range) {
		Random rand = new Random();
		int[] arr = new int[size];
		
		for(int i = 0; i < size; i++) {
			arr[i] = rand.nextInt(range);
		}
		
		return arr;
	}
	
	public static void buildMaxHeap(int [] arr, int heapSize) {
		
		int lastParent = (heapSize / 2) - 1;
		
		for(int i = lastParent; i >= 0; i--) {
			percDown(arr, i, heapSize);
		}
		
	}
	public static void percDown(int [] arr, int i, int heapSize) {
		
		int left = 2 * i + 1;		//calculates the indices of the left and right child
		int right = 2 * i + 2;
		
		int largest = i;			
		
		if(left < heapSize && arr[left] > arr[largest]) {		//Checks if the left child exists and is greater than the current
			largest = left;
		}
		if(right < heapSize && arr[right] > arr[largest]) {		//Check if the right child exists and is greater than the current
			largest = right;
		}
		
		if (largest != i) {				//If a child was larger swap the current with the largest child
			int temp = arr[i];
			arr[i] = arr[largest];
			arr[largest] = temp;
			
			percDown(arr, largest, heapSize);		//recursively percolate down 
		}
		
	}

	
	public static void mergeSortHelper(int[] arr, int left, int right) {
	    
	    if (left >= right) return;		// Base case: one or zero elements

	    int center = (left + right) / 2;		// Find the middle index	    
	    mergeSortHelper(arr, left, center);		// Recursively sort left half	    
	    mergeSortHelper(arr, center + 1, right);		// Recursively sort right half    
	    merge(arr, left, center, right);		// Merge the two sorted halves
	}
	public static void merge(int [] arr, int left, int center, int right) {
		int [] leftArray = Arrays.copyOfRange(arr, left, center + 1);
		int [] rightArray = Arrays.copyOfRange(arr, center + 1, right + 1);
		
		int i = 0; int j = 0; int k = left;
		
		while(i < leftArray.length && j < rightArray.length) {		//Merge Back into array
			if(leftArray[i] <= rightArray[j]) {
				arr[k++] = leftArray[i++];
			} else {
				arr[k++] = rightArray[j++];
			}
		}
		
		while(i < leftArray.length) {		//Copies the remaining elements if any
			arr[k++] = leftArray[i++];
		}
		while(i < rightArray.length) {
			arr[k++] = rightArray[j++];
		}
	}

	
	public static void quickSortHelper(int [] arr, int start, int end) {
		
		if(start < end) {
			int pivot = partition(arr, start, end);		//Partitions the array and gets the final position of the pivot
			quickSortHelper(arr, start, pivot - 1);		//Recursively sorts the left side
			quickSortHelper(arr, pivot + 1, end);		//Recursively sorts the right side
		}
	}
	public static int partition(int [] arr, int start, int end) {
		
		int pivot = arr[end];
		int pivotIndex = start;
		
		for(int i = start; i < end; i++) {
			if(arr[i] < pivot) {
				int temp = arr[i];			//Swap current element with pivot index to group elements less than pivot to the front
				arr[i] = arr[pivotIndex];
				arr[pivotIndex] = temp;
				
				pivotIndex++;		//move to the next insertion point for small elements
			}
		}
		
		int temp = arr[pivotIndex];		//Final swap, places pivot in its sorted place
		arr[pivotIndex] = arr[end];
		arr[end] = temp;
		
		return pivotIndex;		//returns pivot's final position
	}

	
	public static void quickSortCutoffHelper(int [] arr, int start, int end, int cutoff) {
	
		if(start < end) {
			if(end - start + 1 <= cutoff) {
				insertionSortOnRange(arr, start, end);		//fallback to insertion sort
			} else {
				int pivot = partition(arr, start, end);
				quickSortCutoffHelper(arr, start, pivot - 1, cutoff);
				quickSortCutoffHelper(arr, pivot + 1, end, cutoff);
			}
		}
		
		
	}
	public static void insertionSortOnRange(int [] arr, int start, int end) { 
		for(int i = start + 1; i <= end; i++) {
			int key = arr[i];
			int j = i - 1;
			
			while(j >= start && arr[j] > key) {
				arr[j + 1] = arr[j];
				j--;
			}
			arr[j + 1] = key;
		}
	}

	public static void benchmark(String label, int [] arr, Consumer<int[]> sorter) {
		long start = System.nanoTime();		//Records the start time before sort
		sorter.accept(arr);					//runs the sort method passed
		long end = System.nanoTime();		//Records the end time after sorting 
		
		double timeMs = (end - start) / 1_000_000.0;		//Calculates time in milliseconds
		System.out.printf("%-25s took %.3f ms%n", label + ":", timeMs);
	}

}
