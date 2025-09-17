import java.util.Scanner;
 public class Highest{
        public static void main(String args[]){
            int arr[]={100,234,5,6,44,45};
            int max=arr[3];
            for(int i=0;i<arr.length;++i){
                if(arr[i]>max){
                    max=arr[i];
                }
            }System.out.println(max);
        }}