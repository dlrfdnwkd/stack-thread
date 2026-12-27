
public class User2 extends Thread{
	private Stack stack;
	private int count;
	public User2(Stack stack) {
		this.setName("User2");
		this.stack = stack;
	}
	@Override
	public void run() {
		while(!stack.stackIsEmpty()) {
			if(stack.pop()) {
			count++;
			}
		}
		System.out.println("User2 가진 바둑알 갯수 : "+count);
	}
}
