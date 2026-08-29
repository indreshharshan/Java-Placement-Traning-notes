class q18{
    public static void main(String[]args){
        String name="madam";
        String name2="";
        for(int i=name.length()-1;i>=0;i--){
            name2+=name.charAt(i);
        } 
        System.out.print(name.equals(name2)?"Planidrome": "Not");
       
    }
}