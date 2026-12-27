import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Stack stack = new Stack();
		Scanner sc =new Scanner(System.in);
		try {
		System.out.println("바둑알 갯수를 정해주세요.");
		int number = sc.nextInt();
		stack.setSize(number);
		}catch(InputMismatchException e) {
			System.out.println("문자를 입력했습니다.다시 입력해주세요.");
		}
		sc.close();
		for(int i=0;i<stack.getSize();i++) {
			stack.push(1);
		}
		Thread user1 = new User1(stack);
		Thread user2 = new User2(stack);
		user1.start();
		user2.start();
		try {
			user1.join();
			user2.join();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
