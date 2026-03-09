package pdf7b;

//
public class Item {
	//フィールド定義をする
	private String name;
	private int price;

	//引数ありコンストラクタ：引数を使用してフィールドを初期化
	public Item(String name, int price) {
		this.name = name;//商品名
		this.price = price;//価格
	}

	//フィールドの変数を、文字列に加工して出力する
	public void display() {
		System.out.println(name + ":" + price + "円");
	}

	//引数が無い場合、priceを10%値引きする
	void discount() {
		price = price - price * 10 / 100;
	}

	//引数がint１つの場合、priceをその数字%値引きする
	void discount(int discountRate) {
		price = price - price * discountRate / 100;
	}

	/**
	 * @return name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name セットする name
	 */
	public void setName(String name) {
		this.name = name;
		//引数が無い場合、"商品名未定"を設定する
		if (name.equals("")) {
			this.name = "商品名未定";
		}
	}

	/**
	 * @return price
	 */
	public int getPrice() {
		return price;
	}

	/**
	 * @param price セットする price
	 */
	public void setPrice(int price) {
		this.price = price;
		//引数がマイナスの値の場合、価格をゼロ円に設定する
		if (price < 0) {
			this.price = 0;
		}
	}

}
