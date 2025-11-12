package Queueimpl;
import java.util.*;
class QueueToStack{
	Queue<Integer> queue=new ArrayDeque<>();
	
	void push(int e) {
		queue.add(e);
	}
	
	int pop() {
		int temp=queue.size();
		int i=0;
		while(i<temp-1) {
			queue.add(queue.poll());
			i++;
		}
		
		return queue.poll();
	}
	
	int peek() {
		int temp=queue.size();
		int i=0;
		while(i<temp-1) {
			queue.add(queue.poll());
			i++;
		}
		int num=queue.peek();
		queue.add(queue.poll());
		return num;
	}
	
	void print_stack() {
		Integer arr[]=queue.toArray(new Integer[0]);
		for(int i=arr.length-1;i>=0;i--)
			System.out.println(arr[i]+" ");
		
	}
	
	
	


	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		QueueToStack obj=new QueueToStack();

        int choice;
        Scanner in=new Scanner(System.in);
        do
        {
            System.out.println("\nQueue Menu");
           
            System.out.println("1.Push queue");
            System.out.println("2.Pop queue");
            System.out.println("3.Peek queue");
            System.out.println("4.Print queue");
            System.out.println("0.Exit");
          
            System.out.print(":");
            choice=in.nextInt();
            
            switch(choice) {
            case 1:
            	System.out.println("Enter the element");
            	int e=sc.nextInt();
            	obj.push(e);
            	break;
            	
            case 2:
            	System.out.println(obj.pop());
            	break;
            	
            case 3:
            	System.out.println(obj.peek());
            	break;
            
            case 4:
            	obj.print_stack();
            	break;
            case 0:
            	System.out.println("Thanks for using our queue.");
            	break;
            	
            default:
            	break;
            }
        }while(choice!=0);
	}

}
