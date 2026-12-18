import java.util.*;
public class ArrayListPerson { public static void main(String[] args) {
ArrayList<Person> list = new ArrayList<Person>();
list.add(new Person("Alex",16,1.7));
list.add(new Person("Sam",17,1.8));
list.add(new Person("Jordan",16,1.6));
// list.add("My cousin"); // String is not a Person.
for(Person p:list) System.out.println(p.getName());
}}
