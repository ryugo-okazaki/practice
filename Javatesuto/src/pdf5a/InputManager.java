package pdf5a;

import java.util.Scanner;


public class InputManager {
	//staticを付け、クラス変数とする（インスタンスに紐づかない）
	static Scanner scan = new Scanner(System.in);
	//インスタンス変数
	Scanner scan2 = new Scanner(System.in);

	public static String inputString(String prompt) {
		System.out.println(prompt);//受け取った引数を出力する
		String name;//名前
		name = scan.nextLine();//名前に入力値を代入
		return name;//名前を返す
	}
	
	public static int inputNumber(String prompt) {
		System.out.println(prompt);
		int age;
		age = scan.nextInt();
		return age;
	}

	
}
