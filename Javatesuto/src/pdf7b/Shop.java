package pdf7b;

public class Shop {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		
		//Bookクラスの引数ありコンストラクタで、インスタンスを作成
		Music music = new Music("朝に駆ける",255,"YOFUKASHI",275);
		
		//MusicクラスはItemクラスを継承しているので、
		//Itemクラスにあるdisplayメソッドを呼び出せる
		//displayメソッドを呼び出す
		music.display();
		
		 int[] numbers = {60, 80, 40};

	        for (int outer = 0; outer < numbers.length - 1; outer++) {
	            for (int inner = outer + 1; inner < numbers.length; inner++) {
	                System.out.println(numbers[outer] + ", " + numbers[inner]);
	            }
	        }
		
	}

}
