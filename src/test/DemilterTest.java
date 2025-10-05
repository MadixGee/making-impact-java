package test;

import org.example.Demiliter;
import numberrangesummarizer.NumberRangeSummarizer;
import org.junit.jupiter.api.Test;

import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class DemiliterTest {

    private final NumberRangeSummarizer summarizer = new Demiliter();

    @Test
    void testCollect_SimpleNumbers() {
        Collection<Integer> result = summarizer.collect("1, 2, 3, 4, 5");
        assertTrue(result.containsAll(Arrays.asList(1, 2, 3, 4, 5)));
        assertEquals(5, result.size());
    }

    @Test
    void testCollect_WithSpaces() {
        Collection<Integer> result = summarizer.collect("10, 20,  30");
        assertTrue(result.containsAll(Arrays.asList(10, 20, 30)));
    }

    @Test
    void testSummarizeCollection_SingleRange() {
        String summary = summarizer.summarizeCollection(Arrays.asList(1, 2, 3, 4, 5));
        assertEquals("1-5", summary);
    }

    @Test
    void testSummarizeCollection_MultipleRanges() {
        String summary = summarizer.summarizeCollection(Arrays.asList(1, 2, 3, 7, 8, 10, 11, 12));
        assertEquals("1-3, 7-8, 10-12", summary);
    }

    @Test
    void testSummarizeCollection_SingleNumbers() {
        String summary = summarizer.summarizeCollection(Arrays.asList(1, 3, 5));
        assertEquals("1, 3, 5", summary);
    }

    @Test
    void testSummarizeCollection_UnsortedInput() {
        String summary = summarizer.summarizeCollection(Arrays.asList(10, 2, 1, 3));
        assertEquals("1-3, 10", summary);
    }

}
