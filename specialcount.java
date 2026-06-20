class specialcount{
    public static void main(String args[]){
        String str="java@123";
        int digit=0,alphabates=0,specialch=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(Character.isletter()){
                alphabates++;
            }
             else if(Character.isdigit()){
                digit++;
            }
            else{
                specialch++;
            }

        }
        System.out.println("Alphabates:"+alphabates);
        System.out.println("Digit:" +digit);
        System.out.println("Special:"+specialch);
    }
}