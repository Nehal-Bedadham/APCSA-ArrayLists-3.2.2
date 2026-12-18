import java.util.*;
public class ArrayListExample { public static void main(String[] args) {
ArrayList<String> animals = new ArrayList<String>(Arrays.asList("Dog", "Cat", "Frog", "Rabbit"));
System.out.println(animals);
animals.add("Bird");
animals.add(3,"Snake");
System.out.println(animals.get(2));
System.out.println(animals.get(3));
animals.remove("Frog");
System.out.println(animals);
System.out.println(animals.size());
}}
