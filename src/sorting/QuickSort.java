package sorting;

public class QuickSort {
	

	public static void main(String[] args) {
			
		int[] myArray = {2, 3, 6, 0, 1, 5, 4};
		quickSort(myArray, 0, myArray.length-1);
		printArray(myArray);
	}
	
	
	/*  DESCRIPTION - Sorts int[] in ascending order.
	 *  PARAMETERS - int[] array, int left, int right
	 *  RETURN - void
	 */
    public static void quickSort(int[] array, int left, int right)  {
    	
    	// base/stop case (no sublist to sort)
    	if (left > right)
    		return;
    	
    	// base/stop case (sub-array is length 1, nothing to sort)
    	if (left == right)
    		return;
    	
    	// median of three
    	pickPivot(array, left, right);
    	
    	// partition list
    	int pivot = partition(array, left, right);
    
    	// quickSort left and right sides of pivot
    	quickSort(array, left, pivot-1);
    	quickSort(array, pivot+1, right);
    }
   

    /*  DESCRIPTION - Moves pivot (right-most element) to correct location in sorted list.
     *  			  Moves values < pivot to leftof pivot.  Moves all values > pivot to right of pivot.
     *  			  Returns index of pivot. a.length > 1.
     *  PARAMETERS - int[] array, int left, int right
     *  RETURN - int
     */
    public static int partition(int[] array, int left, int right)  {
    	    	
    	// sub-array must be > 1
    	if (left == right)
    		return -1;
    	 	
    	int itemFromLeftIndex = getItemFromLeftIndex(array, left, right);  
    	int itemFromRightIndex = getItemFromRightIndex(array, left, right);  
    		
    	// CONDITION 1 - no itemFromLeft, pivot is right-most item, stop
    	if (itemFromLeftIndex == -1)
    		return right;
    			
    	// CONDITION 2 - no itemFromRight, swap pivot to left-most position, stop
    	else if (itemFromRightIndex == -1)  {
    			
    		swap(array, left, right);
    		return left;
    	}
    		
	    // CONDITION 3: Indexes cross.  Swap itemFromLeft with pivot, stop.
	    else if (itemFromLeftIndex > itemFromRightIndex)  {
        	   
        	swap(array, itemFromLeftIndex, right);
        	return itemFromLeftIndex;
	    }
    		
    	// CONDITION 4: swap elements and repeat (itemFromLeftIndex < itemFromRightIndex), repeat partition
	    else  {
	    	
	    	swap(array, itemFromLeftIndex, itemFromRightIndex);
	    	return partition(array, left, right);
    	}
    }
    
    
    /* DESCRIPTION - Uses "Median of Three" method for selecting pivot.  Orders left, middle and right, then swaps middle with right.
     * PARAMETERS - int[] array, int left, int right
     * RETURN - void
     */
    public static void pickPivot(int[] array, int left, int right)  {
        
    	int middle = (left + right) / 2;

   		if (array[left] > array[middle])
   			swap(array, left, middle);
    		
   		if (array[middle] > array[right])
   			swap(array, middle, right);
    		
   		if (array[left] > array[middle])
   			swap(array, left, middle);
  
    	swap(array, middle, right);
    }
	
    
    /*  DESCRIPTION - Returns index of first value bigger than pivot, starting from the left.
     * 				  Returns -1 if no element is bigger than pivot.
     *  PARAMETERS - int[] array, int left, int right
     *  RETURN - int
     */
	public static int getItemFromLeftIndex(int[] array, int left, int right)  {
		
		int itemFromLeftIndex = -1;
		
		for(int i=left; i<=right; i++)  {
		    
			//if (array[i] < array[right])  {		// DESCENDING
		    if (array[i] > array[right])  {
		        itemFromLeftIndex = i;
		        break;
		    }
		}
		
		return itemFromLeftIndex;
	}
	
	
	/*  DESCRIPTION - Returns index of first value smaller than pivot, starting from the right.
	 * 				  Returns -1 if no element is smaller than pivot.
	 *  PARAMETERS - int[] array, int left, int right
	 *  RETURN - int
	 */
	public static int getItemFromRightIndex(int[] array, int left, int right)  {
		
		int itemFromRightIndex = -1;
		
		for(int i=right; i>=left; i--)  {
		    
			//if (array[i] > array[right]) {		// DESCENDING
		    if (array[i] < array[right])  {
		        itemFromRightIndex = i;
		        break;
		    }
		}
		
		return itemFromRightIndex;
	}
	
	   
	/*  DESCRIPTION - Swaps element x with element y.
	 *  PARAMETERS - int[] array, int x, int y
	 *  RETURN - void
	 */
    public static void swap(int[] a, int x, int y)  {
            
    	int temp = a[x];
    	a[x] = a[y];
    	a[y] = temp;
    }
    
    
    /*  DESCRIPTION - Prints array.
     *  PARAMETERS - int[] array
     *  RETURN - void
     */
	public static void printArray(int[] array)  {
		
		for(int i=0; i<array.length; i++)
            System.out.print(array[i] + " ");
		
		System.out.println();
	}
	
}