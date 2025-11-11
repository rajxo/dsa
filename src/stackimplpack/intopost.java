
package stackimplpack;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Scanner;
public class intopost {

	
	public static int precedence(char ch) {
		int prec=-89;
		if(ch=='+' || ch=='-') {
			prec=1;
		}else if(ch=='*' || ch=='/') {
			prec=2;
		}else if(ch=='(' || ch==')') {
			prec=0;
		}
		return prec;
	}
	
	
	public static String infixtoPost(String str) {
		String post="";
		
		Deque<Character> stack=new ArrayDeque<>();
		
		for(char ch:str.toCharArray()) {
			if(ch>='a' && ch<='z') {
				post+=ch;
			}else if(ch=='(') {
				stack.push(ch);
			}else if(ch ==')') {
				while(!stack.isEmpty() && stack.peek()!='(') {
					post += stack.pop();
				}
				
				if(!stack.isEmpty() && stack.peek() == '(') {
							stack.pop();
				}
			}
			else if(ch=='+' || ch=='-' || ch=='*' || ch=='/') {
				while(!stack.isEmpty() && precedence(stack.peek())>=precedence(ch)) {
					if(stack.peek() == '(') {
						break;
					}
					post += stack.pop();
				}
				stack.push(ch);
			}
			
		}
		
		while(!stack.isEmpty()) {
			char ch = stack.pop();
			if(ch != '(' || ch != ')') {
				post += ch;
			}
		}
		return post;
	}
	
//	public static void main(String args[]) {
//		Scanner sc = new Scanner(System.in);  
//		
//		String str=sc.next();
//		String post = infixtoPost(str);
//		System.out.println(post);
//	}
}

