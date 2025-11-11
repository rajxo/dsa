package stackimplpack;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;


public class Prefix {

    public static void evalPre(String inp)
    {
        Deque<Integer> stack = new ArrayDeque<>();
        int i = inp.length()-1;

        while(i>=0)
        {
            if((inp.charAt(i)-'0') >= 0 && (inp.charAt(i)- '0') <=9 )
            {
                stack.push((inp.charAt(i)-'0'));
            }

            else if(inp.charAt(i) == '+' || inp.charAt(i) == '-' || inp.charAt(i) == '*' || inp.charAt(i) == '/')
            {
                int op1 = stack.pop();
                int op2 = stack.pop();
                if(inp.charAt(i) == '+')
                {
                    stack.push(op1 + op2);
                }
                else if(inp.charAt(i) == '-')
                {
                    stack.push(op1 - op2);
                }
                else if(inp.charAt(i) == '*')
                {
                    stack.push(op1 * op2);
                }
                else if(inp.charAt(i) == '/')
                {
                    stack.push(op1 / op2);
                }
            }
            i--;
        }

        System.out.println("Answer:"+stack.pop());
    }

    public static void main(String[] args) {

        Scanner ip = new Scanner((System.in));

        System.out.println("Enter the Expression:");
        String input = ip.nextLine();

        evalPre(input);

    }
}
