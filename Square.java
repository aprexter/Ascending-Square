package AscendingSquare;


import java.util.Arrays;

public class Square {
    public static void main(String[] args) {
        int a[]={-5,-4,-2,2,7,9};
        int res[]=new int[a.length];
        int s=0;
        int e=a.length-1;
        int temp=0;
        for(int i=a.length-1;i>=0;i--){
            if(Math.abs(a[s])<Math.abs(a[e])){
                temp=a[e];
                e--;
            } else if(Math.abs(a[s])>Math.abs(a[e])){
                temp=a[s];
                s++;
            } else {
                temp=a[s];
                s++;
                e--;
            }
            res[i]=temp*temp;

        }
        System.out.println(Arrays.toString(res));
    }
}
