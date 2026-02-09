package io.kubesphere.devops;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertNull;

/**
 * QuickSort 单元测试。
 */
public class QuickSortTest {

    @Test
    public void testSortNormalArray() {
        int[] arr = {3, 6, 8, 10, 1, 2, 1};
        int[] expected = {1, 1, 2, 3, 6, 8, 10};
        QuickSort.sort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    public void testSortAlreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};
        QuickSort.sort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    public void testSortReverseSorted() {
        int[] arr = {5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5};
        QuickSort.sort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    public void testSortSingleElement() {
        int[] arr = {42};
        int[] expected = {42};
        QuickSort.sort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    public void testSortEmptyArray() {
        int[] arr = {};
        int[] expected = {};
        QuickSort.sort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    public void testSortNullArray() {
        QuickSort.sort(null); // should not throw
    }

    @Test
    public void testSortWithNegativeNumbers() {
        int[] arr = {-3, 5, -1, 0, 2, -8};
        int[] expected = {-8, -3, -1, 0, 2, 5};
        QuickSort.sort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    public void testSortWithDuplicates() {
        int[] arr = {4, 4, 4, 4};
        int[] expected = {4, 4, 4, 4};
        QuickSort.sort(arr);
        assertArrayEquals(expected, arr);
    }
}
