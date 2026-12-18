import java.util.*;
public class RandomPermutation {
 public ArrayList<Horse> next(ArrayList<Horse> horses){
  ArrayList<Horse> remaining=new ArrayList<Horse>(horses);
  ArrayList<Horse> result=new ArrayList<Horse>();
  Random random=new Random();
  while(remaining.size()>0) result.add(remaining.remove(random.nextInt(remaining.size())));
  return result;
 }
}
