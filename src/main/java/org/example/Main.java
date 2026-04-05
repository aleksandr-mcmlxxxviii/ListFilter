package org.example;

import org.example.utils.Filter;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Main {
    private static <T> T[] filter(T[] array, Filter<T> filter) {
        int length = array.length;
        T[] newArray = (T[]) Array.newInstance(array.getClass().getComponentType(), length);
        for (int i = 0; i < length; i++) {
            newArray[i] = filter.apply(array[i]);
        }
        return newArray;
    }

    public static void main(String[] args) {

        Filter<Integer> filter = (n -> n * 2);
        Integer[] ints = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(filter(ints, filter)));

        Filter<Integer> filter3 = (n -> n % 2 == 0 ? null: n);
        Integer[] ints3 = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(filter(ints3, filter3)));

        Filter<String> filter1 = s -> s + "!";
        String[] strings = {"ab", "bc", "cd"};
        System.out.println(Arrays.toString(filter(strings, filter1)));
    }
}
