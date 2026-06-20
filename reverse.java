class reverse{
    public static void main(String args[]){
        String str="aarti";
        String output="";
        for(int i=str.length()-1;i>=0;i--){
            char ch=str.charAt(i);
            output=output+str.charAt(i);
        }
        System.out.println(output);

        
    }
}