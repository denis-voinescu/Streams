import com.sun.jdi.IntegerValue;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    static void main() {

        // Ex 1 -> 2

        List<List<Integer>> listOne = new ArrayList<>(List.of(List.of(1,2,3,4), List.of(5,6,7,8)));

        System.out.println(excerciseOne(listOne));
        System.out.println(exerciseTwo(listOne));

        // Ex 3

        List<String> listTwo = Arrays.asList("Denis", "Alex");

        System.out.println(exerciseThree(listTwo));

        // Ex 4

        List<Integer> listThree = Arrays.asList(1, 2, 3, 7, 5, 2, 5, 1, 2, 7);
        System.out.println(exerciseFour(listThree));

        // Ex 5

        List<String> listFour = Arrays.asList("AAA", "BBBB", "CC", "AAA");
        System.out.println(exerciseFive(listFour));

        // Ex 6

        List<String> listFive = Arrays.asList("AAA", "BBBB", "CC", "DDDD","EE");
        System.out.println(exerciseSix(listFive));

        // Ex 7

        List<Integer> listSix = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println(exerciseSeven(listSix));

        // Ex 8

        List<String> listSeven = Arrays.asList("A", "B", "C", "D", "E");
        System.out.println(exerciseEight(listSeven));

        // Ex 9

        List<String> listEight = Arrays.asList("AAA", "BBBB", "CC");
        System.out.println(exerciseNine(listEight));

        // Ex 10

        List<Integer> listNine = Arrays.asList(1, 2, 3, 4, 5, 6, 7);
        System.out.println(exerciseTen(listNine));

        // Ex 11
        List<Integer> listTen = Arrays.asList(1, 2, 3, 4);
        System.out.println(exerciseEleven(listTen));

        // Ex 12
        List<Integer> listEleven = Arrays.asList(15, 50, 115);
        System.out.println(exerciseTwelve(listEleven));

    }

    static int exerciseTwelve(List<Integer> list) {

        int result = list
                .stream()
                .reduce(0, (a, b) -> a > b ? a : b);

        return result;

    }

    static int exerciseEleven(List<Integer> list) {

        int result = list
                .stream()
                .reduce(0, Integer::sum);

        return result;
    }

    static List<Integer> exerciseTen(List<Integer> list) {

        List<Integer> result = list
                .stream()
                .filter(el -> el % 2 == 0).toList();

        return result;

    }

    static List<Integer> exerciseNine(List<String> list) {

        List<Integer> result = list
                .stream()
                .map(String::length).toList();

        return result;

    }

    static String exerciseEight(List<String> list){

        String result = list
                .stream()
                .collect(Collectors.joining("")) + "\n" +
                list
                        .stream()
                        .collect(Collectors.joining(",")) + "\n" +
                "[" + list
                .stream()
                .collect(Collectors.joining(",")) + "]";

        return result;

    }


    static Map<Boolean, List<Integer>> exerciseSeven(List<Integer> list){

        Map<Boolean, List<Integer>> map = list.stream().collect(Collectors.toMap(el -> el % 2 == 0, el -> new ArrayList<>(List.of(el)), (a,b) ->{
            a.addAll(b);
            return a;
        }));
        return map;
    }

    static Map<Integer, List<String>> exerciseSix(List<String> list){
        Map<Integer, List<String>> map = list
                .stream()
                .collect(Collectors.toMap(String::length, el -> new ArrayList<>(List.of(el)), (a, b) -> {
                    a.addAll(b);
                    return a;
                }));
        return map;
    }

    static Map<String, Integer> exerciseFive(List<String> list){
        Map<String, Integer> map = list
                .stream()
                .collect(Collectors.toMap(el -> el, el -> 1, (a, b) -> a+b)); // Third argument -> merge function. Takes old value, new value and returns result if keys are duplicate and require merging

                return map;
    }

    static SortedSet<Integer> exerciseFour(List<Integer> list) {
        SortedSet<Integer> set = list
                .stream()
                .collect(Collectors.toCollection(TreeSet::new));

        return set;
    }

    static Map<String, Integer> exerciseThree(List<String> list) {

        Map<String, Integer> map = list.stream().collect(Collectors.toMap(el -> el, String::length));

        return map;
    }

    static Set<Integer> exerciseTwo(List<List<Integer>> list){
        Set<Integer> set = new HashSet<>();

        list.forEach(listItem -> {
            Integer result = listItem.stream().reduce(0, Integer::sum);
            set.add(result);
        });

        return set;
    }

    static TreeSet<Integer> excerciseOne(List<List<Integer>> list){
        TreeSet<Integer> set = list.stream().flatMap(List::stream).collect(Collectors.toCollection(TreeSet::new));
        return set;
    }
}
