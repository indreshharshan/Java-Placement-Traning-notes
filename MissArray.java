class MissArray{
    public static void main(String[]args){
        int arr[]={11,14,17,18};
        for(int i=0;i<arr.length-1;i++){
            if(arr[i+1]-arr[i]==3){
                System.out.print(arr[i]+1+ " ");
                System.out.print(arr[i]+2+" ");
            }
        }
    }
}