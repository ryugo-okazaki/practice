package pdf8a;

public class Customer {
	//フィールドを定義する
	private String name;//顧客名
	private int money;//所持金
	//カートに入っている本の情報
	private Book[] bookList=new Book[5];//カートに入っている曲の情報
	//カートに入っている曲の情報
	private Music[] musicList=new Music[5];//カートに入っている曲の情報
	private int bookCount=0;//本の配列[]に入れる値=～番目の本
	private int musicCount=0;//曲の配列[]に入れる値=～番目の曲
	
	//コンストラクタを使用して、フィールドを初期化
	public Customer(String name, int money) {
		//引数をフィールドの変数に代入
		this.name = name;//顧客名
		this.money = money;//所持金
	}


	//フィールドの変数を使用し、顧客情報としてコンソールに出力する
	public void display() {
		System.out.println(name + "様：" + money + "円");
	}
	
	//Shopクラスの
	void addCart(Book book) {
		bookList[bookCount]=book;
		book.display();
		bookCount++;
	}
	
					//↓この引数musicに、[Shopクラスから渡された引数]が入ったMusicクラスの引数ありコンストラクタが入る
	void addCart(Music music) {			//↑(例)("陶器の少年",497,"KanTo Kids",279)
		musicList[musicCount]=music;
		//Musicクラスのdisplayメソッドを使用
		music.display();
		//配列[]の値を１つ増やす
		musicCount++;
	}
	
	void displayCart() {
		int sum=0;
		System.out.println("--カートの中身");
		for (int idx=0;idx<bookCount;idx++) {
			System.out.println(bookList[idx].getName()+bookList[idx].getPrice());
			sum+=bookList[idx].getPrice();
		}
		for (int idx=0;idx<musicCount;idx++) {
			System.out.println(musicList[idx].getName()+musicList[idx].getPrice());
			sum+=musicList[idx].getPrice();
		}
		System.out.println(sum);
		System.out.println(money-sum);
	}
}
