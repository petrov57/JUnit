import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MergerTest {

    private Merger merger;

    @BeforeEach
    public void setUp() {
        merger = new Merger();
    }


    @Test
    public void testFirstListNotSorted() {
        List<Integer> list1 = Arrays.asList(1, 3, 2);
        List<Integer> list2 = Arrays.asList(4, 5);

        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(list1, list2));
    }

    @Test
    public void testSecondListNotSorted() {
        List<Integer> list1 = Arrays.asList(1, 2, 3);
        List<Integer> list2 = Arrays.asList(5, 4);

        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(list1, list2));
    }

    @Test
    public void testSecondListNotSortedAndFirstEmpty() {
        List<Integer> list2 = Arrays.asList(5, 4);

        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(Collections.emptyList(), list2));
    }

    @Test
    public void testFirstListWithDuplicates() {
        List<Integer> list1 = Arrays.asList(1, 2, 2);
        List<Integer> list2 = Arrays.asList(3, 4);

        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(list1, list2));
    }

    @Test
    public void testSecondListWithDuplicates() {
        List<Integer> list1 = Arrays.asList(1, 2);
        List<Integer> list2 = Arrays.asList(3, 3, 4);

        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(list1, list2));
    }

    @Test
    public void testFirstListEmpty(){
        List<Integer> list1 = Collections.emptyList();
        List<Integer> list2 = Arrays.asList(1,2);

        assertEquals(list2, merger.mergeSorted(list1, list2));
    }

    @Test
    public void testSecondListEmpty(){
        List<Integer> list1 = Arrays.asList(1,2);
        List<Integer> list2 = Collections.emptyList();

        assertEquals(list1, merger.mergeSorted(list1, list2));
    }

    @Test
    public void testBothListsEmpty(){
        List<Integer> list1 = Collections.emptyList();
        List<Integer> list2 = Collections.emptyList();

        assertEquals(Collections.emptyList(), merger.mergeSorted(list1, list2));
    }

    @Test
    public void testIdenticalLists(){
        List<Integer> list1 = Arrays.asList(1, 2, 3);
        List<Integer> list2 = Arrays.asList(1, 2, 3);

        assertEquals(list1, merger.mergeSorted(list1, list2));
    }

    @Test
    public void testListsWithoutCommonElements(){
        List<Integer> list1 = Arrays.asList(1, 3, 5);
        List<Integer> list2 = Arrays.asList(2, 4, 6);

        assertEquals(Arrays.asList(1, 2, 3, 4, 5, 6), merger.mergeSorted(list1, list2));
    }

    @Test
    public void testListsWithCommonElements(){
        List<Integer> list1 = Arrays.asList(1, 2, 5);
        List<Integer> list2 = Arrays.asList(2, 5, 6);

        assertEquals(Arrays.asList(1, 2, 5, 6), merger.mergeSorted(list1, list2));
    }

    @Test
    public void testFirstListLarger() {
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> list2 = Arrays.asList(6, 7, 8);

        assertEquals(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8), merger.mergeSorted(list1, list2));
    }

    @Test
    public void testSecondListLarger() {
        List<Integer> list1 = Arrays.asList(1, 2, 3);
        List<Integer> list2 = Arrays.asList(4, 5, 6, 7, 8);

        assertEquals(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8), merger.mergeSorted(list1, list2));
    }

    @Test
    public void testListWithNegatives() {
        List<Integer> list1 = Arrays.asList(-3, -1, 2);
        List<Integer> list2 = Arrays.asList(-2, 0, 1);

        assertEquals(Arrays.asList(-3, -2, -1, 0, 1, 2), merger.mergeSorted(list1, list2));
    }

    @Test
    public void testSingleLists() {
        List<Integer> list1 = Arrays.asList(2);
        List<Integer> list2 = Arrays.asList(1);

        assertEquals(Arrays.asList(1, 2), merger.mergeSorted(list1, list2));
    }

    @Test
    public void testFirstListNull(){
        List<Integer> list2 = Arrays.asList(1,2);
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(null, list2));
    }

    @Test
    public void testSecondListNull(){
        List<Integer> list1 = Arrays.asList(1,2);
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(list1, null));
    }


}
