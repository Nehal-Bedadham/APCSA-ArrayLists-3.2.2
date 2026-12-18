import java.util.*;
public class HorseBarnRunner { public static void main(String[] args) {
HorseBarn barn = new HorseBarn();
ArrayList<Horse> barnSpaces = barn.getSpaces();
for(Horse h : barnSpaces){
 System.out.println(h);
 // Removing during enhanced for traversal causes ConcurrentModificationException.
 // if(h.getName().equals("Patches")) barnSpaces.remove(h);
}
// Previous indexed for loop replaced with a while loop.
int i=0;while(i<barnSpaces.size()){Horse h=barnSpaces.get(i);if(h.getName().equals("Patches")) System.out.println("Bye bye "+barnSpaces.remove(i));else if(h.getName().equals("Lady")) System.out.println("Bye bye "+barnSpaces.remove(i));else i++;}
for(Horse h : barnSpaces) System.out.println(h);
}}
