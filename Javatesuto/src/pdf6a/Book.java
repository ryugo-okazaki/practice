package pdf6a;

//itemクラスを継承し、Bookクラスを作成
public class Book extends Item {
	//新たなフィールド：summaryを作成
	private String summary;
	
	//引数ありコンストラクタ：引数を使用してフィールドを初期化
	public Book(String name,int price,String summary) {
		//親クラスのコンストラクタを呼び出して、名前と価格を初期化
		super(name,price);//題名と価格
		//あらすじを初期化
		this.summary = summary;//あらすじ
	}
	
	//あらすじを出力
	public void dispSummary(){
		System.out.println("＜あらすじ＞");
		System.out.println(summary);
		
	}
	@Override
	public void display() {
		super.display();
		dispSummary();
	}
}
