package stackimplpack;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;
public class Brackets01 {

	public static boolean bracketChecker(String str){
		boolean flag=true;
		Deque<Character> stack= new ArrayDeque<>(); 
		for(char ch:str.toCharArray()) {
			if(ch == '{') {
				stack.push(ch);
			}else if(ch=='}'){
				if(!stack.isEmpty()) {
					stack.pop();
				}else {
					flag=false;
					break;
				}
			}else{
				return false;
			}
		}
		
		if(!stack.isEmpty()) {
			flag=false;
		}
		
		return flag;
	}
	
//    public static void main(String[] args) {
//    	Scanner sc = new Scanner(System.in);
//    	String str = sc.next();
//    	
//    	System.out.println(bracketChecker(str));
//    	
//    }
//	
//    
    
}
