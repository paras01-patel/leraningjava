import java.util.Scanner;
public class Revrse{
    public static void main(String args[]){
    
    
    int arr[]={1,2,3,4,5,6};
    int st=0;
    int end=arr.length-1;

    while(st<arr.length-1){
        int tem=arr[st];
        arr[st]=arr[end];
        arr[end]=tem;
        st++;
        end--;

    }
    for(int i:arr){
        System.out.println(i);
    }
    }


}