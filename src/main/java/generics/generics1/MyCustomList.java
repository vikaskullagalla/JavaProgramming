package main.java.generics.generics1;

import java.util.ArrayList;
import java.util.List;

public class MyCustomList {
    List<String> list = new ArrayList<>();

    public void addElement(String element){
        list.add(element);
    }

    public void removeElement(String element){
        list.remove(element);
    }

    public String toString() {
        return list.toString();
    }

    public String get(int index) {
        return list.get(index);
    }
}
