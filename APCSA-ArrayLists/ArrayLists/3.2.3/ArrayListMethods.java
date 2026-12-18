import java.util.*;
public class ArrayListMethods { public static void main(String[] args) {
Scanner in = new Scanner(System.in);
ArrayList<String> list = new ArrayList<String>(Arrays.asList("Dog","Cat","Rabbit"));
while(true){
 for(int i=0;i<list.size();i++) System.out.println((i+1)+". "+list.get(i));
 System.out.println("a add, i insert, r remove, p replace, q quit");
 String cmd=in.nextLine(); if(cmd.equals("q")) break;
 if(cmd.equals("a")){System.out.println("Name:");list.add(in.nextLine());continue;}
 if(!cmd.equals("i")&&!cmd.equals("r")&&!cmd.equals("p")) continue;
 String name=""; if(!cmd.equals("r")){System.out.println("Name:");name=in.nextLine();}
 System.out.println("Position:"); int pos; try{pos=Integer.parseInt(in.nextLine())-1;}catch(NumberFormatException e){System.out.println("Invalid position");continue;}
 if(pos<0 || pos>=list.size()+(cmd.equals("i")?1:0)){System.out.println("Invalid position");continue;}
 if(cmd.equals("i")) list.add(pos,name); else if(cmd.equals("r")) list.remove(pos); else list.set(pos,name);
}
}}
