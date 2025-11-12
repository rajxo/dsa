package Queueimpl;
import java.util.*;
public class Assignment01 {
     
	
		public Deque<Integer> stack = new ArrayDeque<>();
		//Deque<Integer> auxstack = new ArrayDeque<>();
		
		
		public void enqueue(int num) {
			stack.push(num);	
		}
		
		public int deque() {
			Deque<Integer> auxstack = new ArrayDeque<>();
			while(!stack.isEmpty()) {
				auxstack.push(stack.pop());
			}
			
			int temp= auxstack.pop();
			
			while(!auxstack.isEmpty()) {
				stack.push(auxstack.pop());
			}
			
			//System.out.println(stack);
			return temp;
		}
		
		public void print_queue() {
			Deque<Integer> auxstack = new ArrayDeque<>();
			while(!stack.isEmpty()) {
				auxstack.push(stack.pop());
			}
			
			for(int i:auxstack) {
				System.out.println(i);
			}
			
			while(!auxstack.isEmpty()) {
				stack.push(auxstack.pop());
			}
		}
		
//		public static void main(String[] args) {
//			Assignment01 a1 = new Assignment01();
////			a1.enqueue(23);
////			a1.enqueue(46);
////			a1.enqueue(76);
////			a1.enqueue(786);
////			a1.enqueue(98);
////			a1.enqueue(689);
////			
////			a1.print_queue();
////			
////			//System.out.println(a1.stack);
////			
////			System.out.println(a1.deque());
////			System.out.println(a1.deque());
////			
////			System.out.println("printing the queue : ");
////			
////			a1.print_queue();
//			Scanner sc = new Scanner(System.in);
//			int choice=0;
//			
//			do{
//			  System.out.println("1). enqueue ");
//			  System.out.println("2). deque ");
//			  System.out.println("3). print_queue");
//			  System.out.println("0). exit ");
//			  choice = sc.nextInt();
//			  switch(choice) {
//			  case 1: {
//				  System.out.println("enter the element : ");
//				  int temp = sc.nextInt();
//				  
//				  a1.enqueue(temp);
//				  break;
//			  }
//			  case 2:{
//				  if(!a1.stack.isEmpty()) {
//					  System.out.println(a1.deque());
//				  }else {
//					  System.out.println("queue is empty  ");
//				  }
//				  break;
//			  }
//			  case 3:{
//				  if(!a1.stack.isEmpty()) {
//					  a1.print_queue();
//				  }else {
//					  System.out.println("queue is empty   ");
//				  }
//				  break;
//			  }
//			  case 0:{
//				  System.out.println("thank you   ");
//				  break;
//			  }
//			  default:{
//				  System.out.println("enter the valid input");
//				  break;
//			  }
//			  }
//			}while(choice != 0);
//		}
//	
}
