import java.util.*;
import java.util.Stack;

public class reverse {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        Stack<Character> stack = new Stack<>();

        System.out.print("Input String 1: ");
        String input = scan.nextLine();

        System.out.print("Input String 2: ");
        String input2 = scan.nextLine();

        for(char a : input.toCharArray()){
            stack.push(a);
        }

        String reverse = "";
        while(!stack.isEmpty()){
            reverse += stack.pop();
        }
        //System.out.println(reverse);
        boolean res = (reverse.equals(input2))? true : false;
       System.out.println(res);
    }
}