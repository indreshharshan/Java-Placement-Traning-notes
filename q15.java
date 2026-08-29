class q15{
    public static void main(String[]args){
        int arr[] ={1,2,3,4,1,2};
        for(int i=0;i<arr.length;i++){
            boolean switchh=true;
            for(int j=0;j<arr.length;j++){
                if(i==j)continue;
                if(arr[i]==arr[j]){
                    switchh=false;
                    break;
                }

            }
            if(switchh) System.out.print(arr[i]+" ");
        }
    }
}