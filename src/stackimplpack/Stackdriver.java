package stackimplpack;
import java.util.Scanner;
public class Stackdriver {
 public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	  stack01 s1=new stack01(3);
	  int choice;
	do {
	    System.out.println("enter the choice");
	    System.out.println("1.push");
	    System.out.println("2.pop");
	    System.out.println("3.print");
	    System.out.println("4.peek");
	    System.out.println("0.exit");
	    choice= sc.nextInt();
	    switch(choice) {
	    case 1:{
	    	if(!s1.is_full()) {
	    		int temp = sc.nextInt();
	    		s1.push(temp);
	    	}else {
	    		System.out.println("stack is full ");
	    	}
	    	break;
	    }
	    case 2:{
	    	if(!s1.is_empty()) {
	    		System.out.println(s1.pop());
	    	}else {
	    		System.out.println("stack is empty");
	    	}
	    	break;
	    }
	    case 3:{
	    	if(!s1.is_empty()) {
	    		s1.print_stack();
	    	}
	    	else {
	    		System.out.println("stack is empty");
	    	}
	    }
	    case 4:{
	    	if(!s1.is_empty()) {
	    		System.out.println(s1.peek());
	    	}else {
	    		System.out.println(" stack is empty");
	    	}
	    	break;
	    }
	    case 5:{
	    	System.out.println("thankyou ");
	    	break;
	    }
	    default:{
	    	System.out.println("enter valid input");
	    	break;
	    }
	    }
	    
	}while(choice!=0);
	
	

 }
}
