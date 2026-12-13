package unit13;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * P04 - Stream processing with the Collection framework.
 * A stream is a pipeline:   source  ->  intermediate operations (lazy)  ->  ONE terminal operation
 *   source        : list.stream(), Arrays.stream(arr), Stream.of(...), IntStream.range(...)
 *   intermediate  : filter, map, sorted, distinct, limit, skip, peek       (return a new stream)
 *   terminal      : forEach, collect, count, reduce, min, max, anyMatch, findFirst, sum/average
 * Streams do not change the original collection and can be used only once.
 *
 * @author sandeeprsuthar
 */
public class P04_StreamBasics {

    public static void main(String[] args) {
        List<Integer> marks = Arrays.asList(78, 45, 91, 32, 67, 88, 45, 59, 99, 23);
        System.out.println("marks: " + marks);

        List<Integer> passed = marks.stream().filter(m -> m >= 40).collect(Collectors.toList());
        System.out.println("filter(>= 40)            : " + passed);
        System.out.println("map(+5 grace, max 100)   : " + marks.stream().map(m -> Math.min(100, m + 5)).collect(Collectors.toList()));
        System.out.println("sorted desc, top 3       : " + marks.stream().sorted((a, b) -> b - a).limit(3).collect(Collectors.toList()));
        System.out.println("distinct                 : " + marks.stream().distinct().count() + " unique values");
        System.out.println("count(failed)            : " + marks.stream().filter(m -> m < 40).count());
        System.out.println("reduce(sum)              : " + marks.stream().reduce(0, Integer::sum));
        System.out.println("mapToInt.average         : " + marks.stream().mapToInt(Integer::intValue).average().getAsDouble());
        System.out.println("min / max                : " + marks.stream().min(Integer::compare).get() + " / " + marks.stream().max(Integer::compare).get());
        System.out.println("anyMatch(100)? allMatch(>20)? noneMatch(<0)? : " + marks.stream().anyMatch(m -> m == 100) + " "
                + marks.stream().allMatch(m -> m > 20) + " " + marks.stream().noneMatch(m -> m < 0));
        System.out.println("findFirst(> 90)          : " + marks.stream().filter(m -> m > 90).findFirst().get());
        System.out.println("skip(8)                  : " + marks.stream().skip(8).collect(Collectors.toList()));

        System.out.println("\nLaziness - nothing runs until the terminal operation; only needed elements are processed:");
        Stream.of("delhi", "mumbai", "nadiad", "nagpur", "noida")
              .peek(c -> System.out.println("  looking at " + c))
              .filter(c -> c.startsWith("n"))
              .map(String::toUpperCase)
              .findFirst()
              .ifPresent(c -> System.out.println("  first city with n: " + c));

        System.out.println("\nIntStream: squares of 1..5 = " + IntStream.rangeClosed(1, 5).map(i -> i * i).boxed().collect(Collectors.toList())
                + ", sum of 1..100 = " + IntStream.rangeClosed(1, 100).sum());
        System.out.println("Arrays.stream on String[]: " + Arrays.stream(new String[]{"java", "c", "python"}).map(String::length).collect(Collectors.toList()));
        System.out.println("Stream.iterate (powers of 2): " + Stream.iterate(1, x -> x * 2).limit(10).collect(Collectors.toList()));
        System.out.println("Original list unchanged: " + marks);

        List<String> words = Arrays.asList("stream", "lambda", "java", "list", "map", "filter");
        String joined = words.stream().filter(w -> w.length() > 3).map(w -> w.substring(0, 1).toUpperCase() + w.substring(1)).sorted().collect(Collectors.joining(", ", "[", "]"));
        System.out.println("Old loop vs stream - words longer than 3, capitalised and sorted: " + joined);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit13.P04_StreamBasics
--------------------------------------------------------------------------------
marks: [78, 45, 91, 32, 67, 88, 45, 59, 99, 23]
filter(>= 40)            : [78, 45, 91, 67, 88, 45, 59, 99]
map(+5 grace, max 100)   : [83, 50, 96, 37, 72, 93, 50, 64, 100, 28]
sorted desc, top 3       : [99, 91, 88]
distinct                 : 9 unique values
count(failed)            : 2
reduce(sum)              : 627
mapToInt.average         : 62.7
min / max                : 23 / 99
anyMatch(100)? allMatch(>20)? noneMatch(<0)? : false true true
findFirst(> 90)          : 91
skip(8)                  : [99, 23]

Laziness - nothing runs until the terminal operation; only needed elements are processed:
  looking at delhi
  looking at mumbai
  looking at nadiad
  first city with n: NADIAD

IntStream: squares of 1..5 = [1, 4, 9, 16, 25], sum of 1..100 = 5050
Arrays.stream on String[]: [4, 1, 6]
Stream.iterate (powers of 2): [1, 2, 4, 8, 16, 32, 64, 128, 256, 512]
Original list unchanged: [78, 45, 91, 32, 67, 88, 45, 59, 99, 23]
Old loop vs stream - words longer than 3, capitalised and sorted: [Filter, Java, Lambda, List, Stream]
*/
