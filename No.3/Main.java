import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {

	public static void main(String[] args) throws Exception {
		// n桁の整数x
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String x = br.readLine();

		// 1桁ずつchar配列へ
		char[] array = x.toCharArray();

		// 昇順に並べる
		sort(array);

		// 先頭が '0' の場合の処理
		if (array[0] == '0') {
			for (int i = 1; i < array.length; i++) {
				if (array[i] != '0') {
					// 先頭と入れ替え
					char temp = array[0];
					array[0] = array[i];
					array[i] = temp;
					break;
				}
			}
		}

		// 結果出力
		System.out.println(new String(array));
	}

	// 並べ替えメソッド（バブルソート）
	public static void sort(char[] x) {
		for (int i = 0; i < x.length - 1; i++) {
			for (int j = 0; j < x.length - 1 - i; j++) {
				if (x[j] > x[j + 1]) {
					char w = x[j];
					x[j] = x[j + 1];
					x[j + 1] = w;
				}
			}
		}
	}
}