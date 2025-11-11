package stackimplpack;

import java.util.ArrayDeque;
import java.util.Deque;

public class Assigment01 {

	
	//(a*b-c)/(d+e)
	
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
	
	
//	public static String inToPost(String exp) {
//		String post="";
//		Deque<Character> stack=new ArrayDeque<>();
//		for(char ch:exp.toCharArray()) {
//			if(ch =='(') {
//				stack.push(ch);
//			}else if(ch== '+' || ch=='-' || ch=='*' || ch=='/') {
//				if(precedence(ch)>=precedence(stack.peek())) {
//					stack.push(ch);
//				}else {
//					while(!stack.isEmpty() ) {
//						if(stack.peek() != '(' && stack.peek() !=')') {
//							post+=stack.pop();
//						}
//					}
//				}
//			}
//			else if(ch >='a' && ch<='z') {
//				post+=ch;
//			}
//			else if(ch == ')') {
//				while(!stack.isEmpty()) {
//					if(ch != '(' && ch != ')') {
//						post+= ch;
//					}
//				}
//			}
//		}
//		
//		for(char ch : stack) {
//			if(!stack.isEmpty()) {
//					if(ch != '(' && ch != ')') {
//						post+= ch;
//					}
//			}
//		}
//		
//		return post;
//	}
	
	  public static String inToPost(String exp) {
	        String post = "";
	        Deque<Character> stack = new ArrayDeque<>();

	        for (char ch : exp.toCharArray()) {
	            if (Character.isLetterOrDigit(ch)) {
	                // operand → directly add to postfix
	                post += ch;
	            } 
	            else if (ch == '(') {
	                stack.push(ch);
	            } 
	            else if (ch == ')') {
	                // pop until '(' is found
	                while (!stack.isEmpty() && stack.peek() != '(') {
	                    post += stack.pop();
	                }
	                if (!stack.isEmpty() && stack.peek() == '(') {
	                    stack.pop(); // remove '(' but don't add to post
	                }
	            } 
	            else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
	                // pop while top of stack has higher or equal precedence
	                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(ch)) {
	                    if (stack.peek() == '(') break;
	                    post += stack.pop();
	                }
	                stack.push(ch);
	            }
	        }

	        // pop all remaining operators from the stack
	        while (!stack.isEmpty()) {
	            char t = stack.pop();
	            if (t != '(' && t != ')') {
	                post += t;
	            }
	        }

	        return post;
	    }
	
//	public static void main(String args[]) {
//		String str ="(a+b)/(d-c)";
//		String post=inToPost(str);
//		
//		System.out.println(post);
//	}
}
