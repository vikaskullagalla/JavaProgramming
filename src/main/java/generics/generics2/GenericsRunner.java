package main.java.generics.generics2;

public class GenericsRunner {
    public static void main(String... args)
    {
        MyCustomList<Long> listLong = new MyCustomList();
        listLong.addElement(4L);
        listLong.addElement(5L);
        System.out.println(listLong);
        System.out.println("0th element: " + listLong.get(0));

        MyCustomList<Integer> listInteger = new MyCustomList<>();
        listInteger.addElement(5);
        listInteger.addElement(7);
        System.out.println(listInteger);
        System.out.println("0th element: " + listInteger.get(0));
    }
}
