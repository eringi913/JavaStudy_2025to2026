
/* スッキリわかるJava入門 */

// クラス
public class S3_20251230 {
	//メソッド
	/* mainメソッドの引数って何？
	 * コマンドライン引数
	 * 
	 * Java プログラム名 引数リスト
	 * >Java Main ○○ ○○ ○○
	 * 
	 */
	public static void main(String[] args) {
		
		//メソッドを呼ぶ
		methodA();
		
		//引数を渡す
		methodName();
		
		//戻り値を使う
		System.out.println(add(15,22));
		
		//オーバーロード
		System.out.println(add("あいう","えお"));
		
	}
	
	//メソッドを呼ぶ
	public static void methodA() {
		System.out.println("Hello A");
		methodB();
	}
	public static void methodB() {
		System.out.println("Hello B");
	}
	
	//引数を渡す
	public static void methodName() {
		methodNameOutput("田中");
		methodNameOutput("鈴木");
	}
	public static void methodNameOutput(String NameVal) {
		System.out.println("私の名前は" + NameVal + "です");
	}
	
	//戻り値を使う
	public static int add(int x,int y) {
		int ans = x + y;
		return ans;
	}
	
	//オーバーロード：多重定義、戻り値の型が違う同じ名前のメソッドを定義する
	public static String add(String x, String y) {
		String ans = x + y;
		return ans;
	}
	
	

}
