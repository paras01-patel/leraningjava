import java.util.Scanner;

public class Second {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("give me number betwwen 10 to 20");
        int num = sc.nextInt();

        String result = (num >= 10 && num <= 20) 
                        ? ((num % 2 == 0 && num % 3 == 0) 
                            ? "Valid number: " + num 
                            : "Invalid") 
                        : "Invalid (Number not in range)";

        System.out.println(result);

        sc.close();
    }
}