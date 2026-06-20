class removevowel{
    public static void main(String args[]){
    String str="DEVELOPMENT";
    String output="";
    for(int i=0;i<str.length();i++){
        char ch=str.charAt(i);
        if(ch !='A'&& ch!='E'&& ch!='I'&& ch!='O'&& ch!='U'){
            output=output+ch;
            
        }  
    }
    System.out.print(output);
}
}