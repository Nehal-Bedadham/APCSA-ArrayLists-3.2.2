import java.util.*;
public class HorseBarnRunner { public static void main(String[] args) {
HorseBarn barn = new HorseBarn();
ArrayList<Horse> barnSpaces = barn.getSpaces();
for(int i=0;i<barnSpaces.size();i++){Horse h=barnSpaces.get(i);if(h.getName().equals("Patches")) System.out.println("Bye bye "+barnSpaces.remove(i));else if(h.getName().equals("Lady")) System.out.println("Bye bye "+barnSpaces.remove(i));}
for(Horse h : barnSpaces) System.out.println(h);
}}
