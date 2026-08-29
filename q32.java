class q32{
    public static void main(String[] args) {
    //  int arr[]={10,20,30,40,50};
     // forward array
    //  for(int i=0;i<arr.length;i++){
    //     System.out.print(arr[i]);
    //  }     


   // backward array
//      for(int i=arr.length-1;i>=0;i--){
//     System.out.print(arr[i]+ " ");
//  }  


       // add a number in array
    // int sum=0;
    // for(int i=0;i<arr.length;i++){
    //     sum=sum+arr[i];
    // }
    // System.out.println(sum);
    

    // max element in array
    // int max=arr[0];
    // for(int i=0;i<arr.length;i++){
    //     if(arr[i]>max){
    //         max=arr[i];
    //     }
    // }
    // System.out.println(max);


    // frequency of miss element

    int arr[]={13,14,16,18};
    for(int i=0;i<arr.length-1;i++){
        if(arr[i+1]-arr[i]==2){
           System.out.println(arr[i+1]+" ");
        }
    }

  }  
}
 