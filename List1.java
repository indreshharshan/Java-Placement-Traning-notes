import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class List1 {
    public static void main(String[] args){
        Map<Integer,String> map=new HashMap<>();
        map.put(101,"Dhaya");
        map.put(102,"abc");
        map.put(103,"xyz");
        System.out.println(map);
        for(int i:map.keySet()){
            System.out.print(i+" ");
            
        }
        System.out.println();
        for(String j : map.values()){
    System.out.print(j+" ");
}
        ArrayList<Integer> list=new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(30);
        list.add(50);
        System.out.println(list);
        Set<Integer> set=new TreeSet<>();
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        set.add(10);
        System.out.println(set);

    //    List<Integer> list=new LinkedList<>();
       list.add(1);
       list.add(2);
       list.add(3);
       list.add(4);
       list.add(5);
       list.add(6);

       System.out.println(list);
      list.remove(2);
    list.add(4,45);

       System.out.println(list);

       for(int i:list){
          if(i%2==0){
            System.out.print("Even number : ");
            System.out.println(i);
          }
       }
    for(int i=0;i<2;i++){
        int num=list.get(list.size()-1);
        list.remove(list.size()-1);
        list.add(0,num);
    }
    System.out.println("Clockwise Rotation : "+list);
    for(int i=0;i<2;i++){
        int num=list.get(0);
        list.remove(0);
        list.add(list.size()-1,num);
      
    }   
      System.out.println("AnticlockWise Rotation :"+list); 

      for(int i=0;i<list.size();i++){
        int num=list.get(i);

        if(num%2==0){
            num=num*num;
            list.add(i+1,num);
            i++;
        }

      }
      System.out.println(list);
}

}