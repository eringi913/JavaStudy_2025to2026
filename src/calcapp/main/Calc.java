
/* スッキリわかるJava入門 */

/*
 * 1つのソースファイルに書くのではなく、複数のソースファイルに分けて記述が出来る
 * 
 * 
 * 
 */

// パッケージ
package calcapp.main;

import calcapp.logics.CalcLogic;

//クラス
public class Calc {

	public static void main(String[] args) {
		int a = 15;
		int b = 2;
		int total = CalcLogic.tasu(a,b);
		int delta = calcapp.logics.CalcLogic.hiku(a,b);
		System.out.println(total);
		System.out.println(delta);
	}

}
