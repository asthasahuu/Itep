import java.util.*;
import java.util.Map;
public class mapp{
public static void main(String[] args) {
         HashMap<Integer,String> map = new HashMap<>();
         map.put(1,"Apple");
         map.put(2,"Banana");
            map.put(3,"Orange");

            Set set=map.entrySet();

            Iterator itr=set.iterator();

            while(itr.hasNext()){
                Map.Entry entry=(Map.Entry)itr.next();
                System.out.println("Key: "+entry.getKey()+" Value: "+entry.getValue()); 
            }
         

         }
        }
