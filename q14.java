class q14{
    public static void main(String[]args){
        int arr[]={13,14,17,19};
        int odd=0,even=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==1){
                odd++;
            }else{
                even++;
            }
        }
        
            System.out.print(even==odd? "array Blanced" : "array not Blanced");
    }
}