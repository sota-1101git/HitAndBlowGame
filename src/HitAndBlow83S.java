import java.util.Random;
import java.util.Scanner;

public class HitAndBlow83S {

	public static void main(String[] args) {

		// ゲームの試行回数
		int guessCount = 0;
		final int MAX_GUESS = 10; 
		
		int[] secretNumbers = new int[4];
		// プレイヤーの予想を格納する配列
		int[] guessNumbers = new int[4];
		
		System.out.println("☆☆ Hit & Blow ☆☆");
		
		Random rand = new Random();


		for (int i = 0; i < secretNumbers.length; i++) {
			int num;
			boolean isDuplicate;
			do {
				num = rand.nextInt(10); // 0から9までのランダムな数字を生成
				isDuplicate = false;
				for (int j = 0; j < i; j++) {
					if (secretNumbers[j] == num) {
						isDuplicate = true;
						break;
					}
				}
			} while (isDuplicate); 
			secretNumbers[i] = num; 
		}

		System.out.print("秘密の数字 (開発用): ");
		for (int num : secretNumbers) {
			System.out.print(num);
		}
		System.out.println();

		System.out.println("重複しない4桁の数字を当ててください。");

		// Scannerクラスの変数を作成
		Scanner scanner = new Scanner(System.in);


		while (guessCount < MAX_GUESS) {

			System.out.print((guessCount + 1) + "回目の予想を入力してください (例: 1234): ");
			
			String input = scanner.next(); // プレイヤーの入力を文字列として受け取る

			System.out.println("あなたの予想: " + input);

			for (int i = 0; i < 4; i++) {
				guessNumbers[i] = input.charAt(i) - '0';
			}


			for (int n : guessNumbers) {
				System.out.print(n);
			}
			System.out.println();

			// F-05: Hit/Blow判定
			int hit = 0; // Hitの数を初期化
			int blow = 0; // Blowの数を初期化

			// 外側のループ: 秘密の数字 (secretNumbers) を0番目から順に見ていく
			for (int i = 0; i < 4; i++) { // i は secretNumbers の添字番号

				// 内側のループ: プレイヤーの予想数字 (guessNumbers) を0番目から順に見ていく
				for (int j = 0; j < 4; j++) { // j は guessNumbers の添字番号
					// もし、秘密の数字と予想数字の「値」が同じだったら？
					if (secretNumbers[i] == guessNumbers[j]) {
						// さらに、その数字の「位置」（添字）も同じだったら？
						if (i == j) {
							hit++; // Hit数を1増やす (位置も数字も一致)
						} else {
							blow++; // Blow数を1増やす (数字は一致するが位置が違う)
						}

						// HitまたはBlowが確定したら、次の秘密の数字の判定に移るため、内側のループを抜ける。
						break;
					}
				}
			}
			
			
			

		}

		System.out.println("ゲーム終了！");
		scanner.close(); // Scannerを閉じる
	}

}
