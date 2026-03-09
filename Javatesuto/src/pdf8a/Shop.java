package pdf8a;


public class Shop {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		System.out.println("--顧客情報");
		
		//Customerクラスの引数ありコンストラクタを使用し、customer1インスタンスを作成
		Customer customer1 = new Customer("田中", 5000);
		System.out.println();
		customer1.display();
		System.out.println();
		
		//Musicクラスの引数ありコンストラクタを使用し、music1インスタンスを作成
								//↓の引数はMusicクラスの引数ありコンストラクタに渡される
		Music music1=new Music("陶器の少年",497,"KanTo Kids",279);
		
		//Bookクラスの引数ありコンストラクタを使用し、bookインスタンスを作成
		Book book=new Book("Java入門",3450,"講師太郎","中学間");
		
		//Musicクラスの引数ありコンストラクタを使用し、music2インスタンスを作成
		Music music2=new Music("朝に駆ける",255,"YOFUKASHI ",275);
		
		customer1.addCart(music1);
		System.out.println("をカートに入れました。");
		System.out.println();
		
		customer1.addCart(book);
		System.out.println("をカートに入れました。");
		System.out.println();
		
		customer1.addCart(music2);
		System.out.println("をカートに入れました。");
		
		System.out.println();
		
		customer1.displayCart();
	}
}
