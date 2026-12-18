import java.util.*;
import java.io.*;
public class HorseBarn {
 private ArrayList<Horse> spaces = new ArrayList<Horse>();
 public HorseBarn(){
  try(Scanner in=new Scanner(new File("horsedata.csv"))){
   while(in.hasNextLine()) {String line=in.nextLine().trim(); if(line.isEmpty()){if(in.hasNextLine()) spaces.add(null);continue;} String[] p=line.split(",");spaces.add(new Horse(p[0],Integer.parseInt(p[1].trim())));}
  }catch(FileNotFoundException e){System.out.println("horsedata.csv not found");}
 }
 public ArrayList<Horse> getSpaces(){return spaces;}
}
