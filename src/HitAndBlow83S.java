import java.util.Random;
import java.util.Scanner;

public class HitAndBlow83S {

	public static void main(String[] args) {

		int guessCount = 0;
		final int MAX_GUESS = 10; 
		
		int[] secretNumbers = new int[4];
		int[] guessNumbers = new int[4];
		
		System.out.println("☆☆ Hit & Blow ☆☆");
		
		Random rand = new Random();


		for (int i = 0; i < secretNumbers.length; i++) {
			int num;
			boolean isDuplicate;
			do {
				num = rand.nextInt(10); 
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

		Scanner scanner = new Scanner(System.in);


		while (guessCount < MAX_GUESS) {

			System.out.print((guessCount + 1) + "回目の予想を入力してください (例: 1234): ");
			

			System.out.println("あなたの予想: " + input);

			for (int i = 0; i < 4; i++) {
				guessNumbers[i] = input.charAt(i) - '0';
			}


			for (int n : guessNumbers) {
				System.out.print(n);
			}
			System.out.println();

			int hit = 0; 
			int blow = 0; 

			for (int i = 0; i < 4; i++) {

				for (int j = 0; j < 4; j++) {

					if (secretNumbers[i] == guessNumbers[j]) {
						if (i == j) {
							hit++; 
						} else {
							blow++; 
						}

						break;
					}
				}
			}
			
			
			

		}

		System.out.println("ゲーム終了！");
		scanner.close();
	}

}
