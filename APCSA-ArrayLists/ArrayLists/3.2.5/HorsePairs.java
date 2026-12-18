import java.util.*;
public class HorsePairs { public static void main(String[] args) {
HorseBarn barn = new HorseBarn();
ArrayList<Horse> barnSpaces = barn.getSpaces();
RandomPermutation random=new RandomPermutation();
ArrayList<Horse> pairs=random.next(barnSpaces);
for(int i=0;i<pairs.size();i+=2){
 if(i+1<pairs.size()) System.out.println(pairs.get(i)+" and "+pairs.get(i+1));
 else System.out.println(pairs.get(i)+" has no partner.");
}
}}
