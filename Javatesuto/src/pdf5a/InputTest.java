package pdf5a;

public class InputTest {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		//インスタンスを使わないやり方
		
		//inputStringメソッドに引数を渡す
		//入力された名前が返ってくる
		//変数nameに代入
		String name=InputManager.inputString("名前を入力して下さい");
		
		//クラス変数なら、クラスを直接呼び出すだけでOK
		InputManager.scan.nextLine();
		
		//上に同じ
		int age=InputManager.inputNumber("年齢を入力して下さい");
		
		System.out.println();
		
		System.out.println(name+"さんは"+age+"歳です。");
		
	}

}
