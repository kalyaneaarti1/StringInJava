class mergearray{
    public static void main(String args[]){
        int [] sem1={12,23,34};
        int [] sem2={11,33,44};
        int [] total=new int[sem1.length + sem2.length ];
        int index=0;
        for(int i=0;i<sem1.length;i++){
            total[i]=sem1[i];
            index++;
        }
        for(int i=0;i<sem2.length;i++){
            total[index]=sem2[i];
            index++;
        }
        for(int single : total){
            System.out.print(single +" ");
        }

    }
}