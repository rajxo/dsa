package stackimplpack;

public class stack01 {
int top;
int stack[];

int maxsize;

public stack01(int maxsize) {
	top=-1;
	this.maxsize=maxsize;
	
	this.stack=new int[maxsize];
	
}

public void push(int num) {
	stack[++top]=num;
}

public int pop() {
	
		return(stack[top--]);
	
}

public boolean is_empty() {
	return top==-1;
}

public boolean is_full() {
	return top==maxsize-1;
}

public int peek() {
	return stack[top];
}

public void print_stack() {
	for(int i =top ;i>=0;i--) {
		System.out.println(stack[i]);
	}
}

}



