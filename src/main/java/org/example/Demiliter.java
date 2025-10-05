package org.example;


import java.util.ArrayList;
import java.util.Collection;

import numberrangesummarizer.NumberRangeSummarizer;

public class Demiliter implements NumberRangeSummarizer {

    @Override
    public Collection<Integer> collect(String input) {
        String[] parts = input.split(",");
        Collection<Integer> numbers = new ArrayList<>();
        for (String part : parts) {
            int number = Integer.parseInt(part.trim());
            numbers.add(number);
        }
        return numbers;
    }

    @Override
    public String summarizeCollection(Collection<Integer> input) {
        ArrayList<Integer> sortedList = new ArrayList<>(input);
        sortedList.sort(Integer::compareTo);

        StringBuilder result = new StringBuilder();
        int start = sortedList.get(0);
        int end = start;

        for (int i = 1; i < sortedList.size(); i++) {
            int current = sortedList.get(i);
            if (current == end + 1) {
                end = current;
            } else {
                result.append(formatRange(start, end)).append(", ");
                start = current;
                end = start;
            }
        }
        result.append(formatRange(start, end));

        return result.toString();
    }

    private String formatRange(int start, int end) {
        if (start == end) {
            return String.valueOf(start);
        } else {
            return start + "-" + end;
        }
    }

}
