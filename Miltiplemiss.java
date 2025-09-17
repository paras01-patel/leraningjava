import java.util.Scanner;
 public class Miltipemiss{
        public static void main(String args[]){
       
       int arr[]={1,5,7,9,11,21};
       for(int i=0;i<arr.length-1;++i){
        if(arr[i+1]-arr[i]>i){
            for(int j=arr[i]+1;j<arr[i+1];++j){
                System.out.println(j);
            }
        }
       }
       
       
        }}

