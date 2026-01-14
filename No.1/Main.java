import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		// Aマス
		int A = Integer.parseInt(br.readLine().trim());

		// スタートを除いた進むマス
		int distance = A - 1;

		// 最小回数（切り上げ）
		int result = (distance + 5) / 6;

		// 結果出力
		System.out.println(result);
	}
}