import java.util.*;
public class HorseBarnRunner { public static void main(String[] args) {
HorseBarn barn = new HorseBarn();
ArrayList<Horse> barnSpaces = barn.getSpaces();
barnSpaces.removeIf(h -> h == null);
if(barnSpaces.size()==0){System.out.println("No horses in barn.");return;}
int sum=0; Horse light=barnSpaces.get(0), heavy=light;
for(Horse h:barnSpaces){sum+=h.getWeight();if(h.getWeight()<light.getWeight()) light=h;if(h.getWeight()>heavy.getWeight()) heavy=h;}
double average=(double)sum/barnSpaces.size();
System.out.println("Average weight: "+average);
System.out.println("Horses weighing more than average:");
for(Horse h:barnSpaces) if(h.getWeight()>average) System.out.println(h.getName()+"("+h.getWeight()+")");
System.out.println("Heaviest horse: "+heavy+" at "+heavy.getWeight());
System.out.println("Lightest horse: "+light+" at "+light.getWeight());
System.out.println("Added and deleted:");
int i=0;
while(i<barnSpaces.size()){
 Horse h=barnSpaces.get(i);
 if(h.getName().equals("Duke")){System.out.println("Bye bye "+h);barnSpaces.set(i,new Horse("Princess",1445));i++;}
 else if(h.getName().equals("Silver")){barnSpaces.add(i+1,new Horse("Chief",1505));i+=2;}
 else if(h.getName().equals("Buddy")){barnSpaces.add(i,new Horse("Gypsy",1335));barnSpaces.add(i+2,new Horse("Magic",1425));i+=3;}
 else i++;
}
for(Horse h:barnSpaces) System.out.println(h+": "+h.getWeight());
}}
