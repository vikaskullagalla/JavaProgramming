package main.java.generics.generics1;

public class GenericsRunner {
    public  static void main(String... args){
        MyCustomList listString = new MyCustomList();
        listString.addElement("Vikas");
        listString.addElement("Kullagalla");
        System.out.println(listString);
        System.out.println("0th element: " + listString.get(0));
    }
}
