package exception;
//try catch 문 테스트

import java.util.InputMismatchException;
import java.util.Scanner;

class MyException extends Exception{ //exception 정의
	public MyException(String msg) {
		super(msg);
	}
}

public class ExceptionTest {
	public static int inputNumber() throws InputMismatchException, MyException {
		Scanner scan = new Scanner(System.in);
		System.out.println("입력>");
		int num = scan.nextInt();
		if(num < 0) throw new MyException("입력값은 0보다 커야 합니다.");
//		System.out.println(num);
		return num;
	}

	public static void main(String[] args) {
		try {
			int num = inputNumber();
			System.out.println(num);
		} catch (InputMismatchException e) {
			System.out.println("입력 오류입니다. 정수를 입력하세요.");
		} catch (MyException e) {
			System.out.println(e.getMessage());
		}
//		Scanner scan = new Scanner(System.in);
//		
//		try {
//			System.out.println("입력>");
//			int num = scan.nextInt();
//			System.out.println(num);
//		}catch (InputMismatchException e) {
//			System.out.println(e.getMessage());
//		}
//		String str = scan.nextLine();
//		System.out.println();
		
	}

}
