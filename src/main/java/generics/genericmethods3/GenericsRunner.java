package main.java.generics.genericmethods3;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class GenericsRunner {

    static <X> X doubleValue(X value) {
        return value;
    }

    static <X extends List> void duplicate(X list) {
        list.addAll(list);
    }

    //upper bound wildcard
    static double sumOfNumbers(List<? extends Number> numbers){
        double sum = 0.0;
        for(Number number : numbers){
            sum+=number.doubleValue();
        }
        return sum;
    }

    //lower bound wildcard
    static void addSomeValues(List<? super Number> numbers){
        numbers.add(1);
        numbers.add(1.1);
        numbers.add(1L);
    }

    public static void main(String... args) {

        List<Number> emptyList = new ArrayList<>();
        addSomeValues(emptyList);
        System.out.println(emptyList+"\n");

        System.out.println(sumOfNumbers(List.of(1, 2, 3, 4, 5)));
        System.out.println(sumOfNumbers(List.of(1.1, 2.1, 3.1, 4.1, 5.1)));
        System.out.println(sumOfNumbers(List.of(1L, 2L, 3L, 4L, 5L)));

        List<Integer> listInt = new Vector<>(List.of(1, 2, 3));//could be ArayList, LinkedList also
        duplicate(listInt);
        System.out.println("\n"+listInt);

        MyCustomList<String> listString = new MyCustomList<>();
        listString.addElement("Vikas");
        listString.addElement("Kullagalla");
        System.out.println("\n"+listString);
        System.out.println("0th element: " + listString.get(0));

        MyCustomList<Integer> listInteger = new MyCustomList<>();
        listInteger.addElement(5);
        listInteger.addElement(7);
        System.out.println(listInteger);
        System.out.println("0th element: " + listInteger.get(0));

        String result = doubleValue("K");  // returns ""
        Integer number = doubleValue(42);    // returns 42
        List<String> arrayList = doubleValue(new ArrayList<>());
        System.out.println("\n"+result);
        System.out.println(number);
        System.out.println(arrayList);
    }
}
