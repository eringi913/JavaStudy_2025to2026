
/* スッキリわかるJava入門 */

// クラス
public class S2_20251220 {
	// メソッド
	public static void main (String [] arges) {
		
		//変数
		System.out.println("--- 変数 ---");
		
		int age;
		age = 20;
		age += 20;
		age++;
		System.out.println("私の年齢は\"" + age + "\"です。");
		
		//ランダム
		System.out.println("--- ランダム ---");
		
		int r = new java.util.Random().nextInt(90);
		System.out.println("ぼくの年齢は\"" + r + "\"です。");
		
		//繰り返し
		System.out.println("--- 繰り返し ---");
		
		int i;
		i=0;
		while(i < 5) {
			if ((i % 2) == 0) {
				System.out.println("偶数：" + i);
			} else {
				System.out.println("奇数：" + i);
			};
			i++;
		}
		
		//分岐
		System.out.println("--- 分岐 ---");
		
		String s;
		s = "い";
		if (s.equals("あ")) {
			System.out.println("あ");
		}else {
			System.out.println("い");
		}
		
		//配列
		System.out.println("--- 配列 ---");
		
		int[] score1;
		score1 = new int[5];
		
		int[] score2 = new int[11];
		
		int[] score3 = new int[] {100,150,200,300,550,600};
		
		int kobakos;
		
		kobakos = score1.length;
		System.out.println(kobakos);
		
		kobakos = score2.length;
		System.out.println(kobakos);
		
		for(int j = 0; j < score3.length; j++ ) {
			System.out.println(score3[j]);
		}
		
		for(int k : score3 ) {
			System.out.println(k);
		}
		
		//GG：ガベージコレクション
		score1 = null;
		score2 = null;
		score3 = null;
		
		
	}
}
