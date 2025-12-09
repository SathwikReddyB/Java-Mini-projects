import java.util.Scanner;

public class StringProblems {
    public static String reverse(String str){
        String reversed = "";
        for(int i = str.length() - 1; i >= 0; i--){
            reversed = reversed + str.charAt(i);
        }
        return reversed;
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        System.out.println(reverse(input));
    }
}
