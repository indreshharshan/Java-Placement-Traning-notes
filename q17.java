class q17{
    public static void main(String[]args){
        int arr[][]={{2,3,4,},{5,6,7,},{8,9,0}};
            for(int i=0;i<arr.length;i++){
                int max=arr[i][0];
                for(int j=0;j<arr.length;j++){
                    if(arr[i][j]>max){
                        max=arr[i][j];
                         System.out.print(max);
                    }
                }
            }System.out.println();
        
    }
}