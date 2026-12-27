import java.util.ArrayList;
import java.util.Random;

public class Stack {
	private ArrayList<Integer> stack = new ArrayList<Integer>();
	private int size;
	private int round=1;
	public void setSize(int size) {
		this.size = size;
	}
	public int getSize() {
		return size;
	}
	public boolean stackIsFull() {
		if(stack.size()>=size) {
			return true;
		}
		return false;
	}
	public boolean stackIsEmpty() {
		if(stack.size()==0) {
			return true;
		}
		return false;
	}
	public void push(int number) {
		if(!stackIsFull()) {
		stack.add(number);
		}
	}
	public synchronized boolean pop() {
		notify();
		if(!stackIsEmpty()) {
		stack.remove(stack.size()-1);
		System.out.println(round+"라운드 가져간 사람 : "+Thread.currentThread().getName());
		round++;
		try {
			Random random = new Random();
			int time = random.nextInt(2500)+500;
			Thread.sleep(time);
			return true;
		}catch(Exception e)	{
			e.printStackTrace();
		}
		}
		return false;
}
}
