package pdf8a;

//itemクラスを継承し、Bookクラスを作成
public class Book extends Item {
	//新たなフィールド：summaryを作成
	private String author;
	private String publisher;
	
	//引数ありコンストラクタ：引数を使用してフィールドを初期化
	public Book(String name,int price,String author,String publisher) {
		//親クラスのコンストラクタを呼び出して、名前と価格を初期化
		super(name,price);//題名と価格
		//あらすじを初期化
		this.author=author;
		this.publisher=publisher;
	}
	
	//あらすじを出力
	public void dispSummary(){
		System.out.println("（"+author+"/"+publisher+"）");
		
		
	}
	@Override
	public void display() {
		super.display();
		dispSummary();
	}
}
