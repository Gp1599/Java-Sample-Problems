/**
 * This is an example of how I optimize a Java method that a client gives me.
 */
public class JavaSampleProblem2 {

    /**
     * Creates the sorted version of the input integer array.
     * @param input the specified input array to create the sorted version of.
     * @return the sorted version of the specified input array
     */
    public static int[] sortIntArray(int[] input){
        return sortIntArrayEfficient(input);
    }
    
    // This uses O(N^2) where N = number of elements in input
    public static int[] sortIntArrayInefficient(int[] input){
        //Initialize a copy of the input array to be used for sorting
        int[] sorted = new int[input.length];
        for(int i = 0; i < input.length; i++){
            sorted[i] = input[i];
        }

        //Use selection sort to sort the result array
        for(int i = 0; i < sorted.length; i++){
            int minimum = Integer.MAX_VALUE;
            int minimumI = 0;
            for(int j = i; j < sorted.length; j++){
                int currentElement = sorted[j];
                if(currentElement < minimum){
                    minimum = currentElement;
                    minimumI = j;
                }
            }

            //Swap the minimum selected element with the ith element
            int temp = sorted[minimumI];
            sorted[minimumI] = sorted[i];
            sorted[i] = temp;
        }

        return sorted;
    }

    //This uses O(N * log2N) where N is the number of elements in the input array.
    public static int[] sortIntArrayEfficient(int[] input){
        return mergeSort(input, 0, input.length - 1);
    }

    private static int[] mergeSort(int[] input, int start, int end){
        //Initialize the size variable
        int size = end - start + 1;

        //Base case: if the size is no more than 1 element
        if(size == 0){
            int[] base = {0};
            return base;
        }
        if(size == 1){
            int[] base = {input[start]};
            return base;
        }

        //Retrieve the merge-sorted arrays from one half of the array and the other
        int[] left = mergeSort(input, start, start + size/2 - 1);
        int[] right = mergeSort(input, start + size/2, end);

        //Initialized the merged array
        int[] merged = new int[left.length + right.length];

        int li = 0;
        int ri = 0;

        int mi = 0;
        while(mi < merged.length){
            int leftValue = left[li];
            int rightValue = right[ri];
            if(leftValue < rightValue){
                merged[mi] = leftValue;
                li++;
                if(li >= left.length){
                    do{
                        mi++;
                        rightValue = right[ri];
                        merged[mi] = rightValue;
                        ri++;
                    } while(mi < merged.length && ri < right.length);
                    break;
                }
            } else {
                merged[mi] = rightValue;
                ri++;
                if(ri >= right.length){
                    do {
                        mi++;
                        leftValue = left[li];
                        merged[mi] = leftValue;
                        li++;
                    } while (mi < merged.length && li < left.length);
                    break;
                }
            }
            mi++;
        }
        return merged;
    }
}
