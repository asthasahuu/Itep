import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

public class q1{
public static void main (String args[]){

    ArrayList<Integer> list = new ArrayList<>();
  list.add(100);
  list.add(200);
   list.add(300);
  list.add(300);
   list.add(500);
  list.add(700);

  System.out.println(list);

  int arr[]=new int[list.size()];
  for(int i=0;i<list.size();i++){
    arr[i]=list.get(i);

  }
  System.out.println("Array elements are:");
for(int ele:arr){
  System.out.println(ele);
}

}
}