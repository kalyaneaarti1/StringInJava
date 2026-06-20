import java.util.Scanner;
class counthowmanytimenum{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int [] arr={20,20,13,14,10};
        int count=0;
        // int search=20;
        System.out.print("search ele:");
        int search=sc.nextInt();
        for(int i=0;i<arr.length;i++){
            if(arr[i]==search){
                count++;
            }
        }
        System.out.print("count is:" +count);

    }
}