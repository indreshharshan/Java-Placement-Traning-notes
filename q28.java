class q28{
    public static void main(String[]aws){
      // creation of node   ----> step 2
      node first=new node("abc");
      node second=new node("efg");
      node third=new node("ijk");
      node four=new node("lmn");

      // Connection(link) of node    ---> step 3
      first.next=second;
      second.next=third;
      third.next=four;

      //Traversal of node     ----> step 4
      node temp=first;
      while(temp!=null){
        System.out.print(temp.data+ " ---> ");
        temp=temp.next;
      }
      temp=first;

    }
}

// node class creation   ---> step 1
class node{
    String data;
    node next;
    node(String data){
      this.data=data;
    }
}