package pdf6a;

public class Shop {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		
		//Bookクラスの引数ありコンストラクタで、インスタンスを作成
		Book name = new Book("吾輩は犬である",1000,"物語の語り手は、雄犬。彼に名前はなく・・・");
		
		//BookクラスはItemクラスを継承しているので、
		//Itemクラスにあるdisplayメソッドを呼び出せる
		//displayメソッドを呼び出す
		name.display();
		
		
	}

}
