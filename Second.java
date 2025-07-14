
import java.util.Scanner;
 public class Second{
        public static void main(String args[]){


Scanner obj=new Scanner(System.in);
  int month=obj.nextInt();
  if(month<=12){
    if(month==1||month==3||month==5||month==7||month==8||month==10||month==12) {
        System.out.print("31");
    }
     else if( month==4|| month==6 ||month==9 ||month==11){
        System.out.print("30");

    } else if(month==2){
        System.out.print("28");
    }

    else{
        System.out.print("invalid input");
    }
  }
        }
 }