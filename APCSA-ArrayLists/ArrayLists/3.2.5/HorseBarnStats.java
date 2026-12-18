import java.util.*;
public class HorseBarnStats { public static void main(String[] args) {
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
}}
