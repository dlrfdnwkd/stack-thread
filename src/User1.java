
public class User1 extends Thread{
	private Stack stack;
	private int count;
	public User1(Stack stack) {
		this.setName("User1");
		this.stack = stack;
	}
	@Override
	public void run() {
		while(!stack.stackIsEmpty()) {
			if(stack.pop()) {
				count++;
			}		
		}
		System.out.println("User1 가진 바둑알 갯수 : "+count);
	}
}
