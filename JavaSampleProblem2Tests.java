import java.util.*;

import org.junit.Test;
import org.junit.Assert;

public class JavaSampleProblem2Tests {

    private static final int STARTING_VALUE = 100000;
    @Test
    public void testSelectionSort(){
        int[] input = createArray(STARTING_VALUE, 0, 5, false);
        int[] expected = createArray(0, STARTING_VALUE, 5, true);
        Assert.assertArrayEquals(expected, JavaSampleProblem2.sortIntArrayInefficient(input));
    }

    @Test
    public void testMergeSort(){
        int[] input = createArray(STARTING_VALUE, 0, 5, false);
        int[] expected = createArray(0, STARTING_VALUE, 5, true);
        Assert.assertArrayEquals(expected, JavaSampleProblem2.sortIntArrayEfficient(input));
    }

    @Test
    public void testChosenSort(){
        int[] input = createArray(STARTING_VALUE, 0, 5, false);
        int[] expected = createArray(0, STARTING_VALUE, 5, true);
        Assert.assertArrayEquals(expected, JavaSampleProblem2.sortIntArray(input));
    }

    public static int[] createArray(int start, int end, int delta, boolean ascending){
        int[] list;
        if(ascending){
            int size = 0;
            for(int i = start; i <= end; i += delta){
                size++;
            }
            list = new int[size];
            for(int i = 0; i < size; i++){
                list[i] = start + i * delta;
            }
        } else {
            int size = 0;
            for(int i = start; i >= end; i -= delta){
                size++;
            }
            list = new int[size];
            for(int i = 0; i < size; i++){
                list[i] = start - i * delta;
            }
        }
        return list;
    }

}
