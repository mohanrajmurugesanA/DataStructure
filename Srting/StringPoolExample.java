package Srting;

import java.util.ArrayList;

public class StringPoolExample 
{
 public static void main(String[] args) {
  String a="Mohan";
  String b="Mohan";
  System.out.println(a==b);  //to compare the same of the object.
  
  String a1=new String("Mohan"); //new object
  String b1=new String("Mohan");// new object
  System.out.println(a1==b1); 
  
  System.out.println(a1.equals(b1)); //it check the only value.
  System.out.println(67);

  
  System.out.println("Mohan"+new ArrayList<>());
  System.out.printf("%.2f",Math.PI);
  
  System.out.printf("Hello %s and %s","Mohan","Raj");
  System.out.println();
  System.out.println(Integer.MAX_VALUE);
 }
}
