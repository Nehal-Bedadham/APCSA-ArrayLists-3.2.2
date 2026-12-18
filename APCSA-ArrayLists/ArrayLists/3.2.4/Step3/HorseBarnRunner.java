import java.util.*;
public class HorseBarnRunner { public static void main(String[] args) {
HorseBarn barn = new HorseBarn();
ArrayList<Horse> barnSpaces = barn.getSpaces();
for(Horse h : barnSpaces) System.out.println(h);
}}
