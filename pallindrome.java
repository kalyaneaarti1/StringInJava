class pallindrome{
    public static void main(String args[]){
        String str="aarti";
        String temp="aarti";
        String output="";
        for(int i=temp.length()-1;i>=0;i--){
            char ch=temp.charAt(i);
            output=output+str.charAt(i);


        }
        System.out.println(output);
        if(output==str){
            System.out.println("pallindrome");
        
        }
        else{
             System.out.println(" no pallindrome");

        }
        
    }
}