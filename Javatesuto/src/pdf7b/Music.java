package pdf7b;

//Itemクラスを継承し、Musicクラスを作成
public class Music extends Item {
	//新たなフィールドを作成
	private String singer;//歌手
	private int size;//再生時間（秒）
	
	//引数ありコンストラクタ：引数を使用してフィールドを初期化
	public Music(String name,int price,String singer,int size) {
		//親クラスのコンストラクタを呼び出して、名前と価格を初期化
		super(name,price);//題名と価格
		//歌手と再生時間を初期化
		this.singer=singer ;//歌手
		this.size=size ;//再生時間
	}
	
	//歌手名と再生時間を表示
		public void dispSummary(){
			System.out.println("（"+singer+"/"+size+"秒）");
		}
		
	@Override
	public void display() {
		super.display();
		dispSummary();
	}
	
}
