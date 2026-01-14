import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {
	public static void main(String[] args) throws Exception {
		// 棋譜S
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String S = br.readLine().trim();

		// 盤面
		ArrayList<Character> board = new ArrayList<>();
		board.add('B'); // 初期：黒
		board.add('W'); // 初期：白

		for (int i = 0; i < S.length(); i++) {
			char move = S.charAt(i);
			char color = (i % 2 == 0) ? 'B' : 'W'; // 0手目=黒

			if (move == 'L') {
				// 左に置く
				board.add(0, color);

				// 右方向にひっくり返しチェック
				for (int j = 1; j < board.size(); j++) {
					if (board.get(j) == color) {
						// 間を全てひっくり返す
						for (int k = 1; k < j; k++) {
							board.set(k, color);
						}
						break;
					}
				}
			} else { // 'R'の場合
				// 右に置く
				board.add(color);

				// 左方向にひっくり返しチェック
				for (int j = board.size() - 2; j >= 0; j--) {
					if (board.get(j) == color) {
						// 間を全部ひっくり返す
						for (int k = j + 1; k < board.size() - 1; k++) {
							board.set(k, color);
						}
						break;
					}
				}
			}
		}

		// 数を数える
		int black = 0;
		int white = 0;
		for (char c : board) {
			if (c == 'B') {
				black++;
			} else {
				white++;
			}
		}

		// 結果出力
		System.out.println(black + " " + white);
	}
}