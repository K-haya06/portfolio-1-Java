import java.util.Scanner;

public class AF24025_木口颯人_Carの利用 {

	public static void main(String[] args) {
		Scanner stdIn = new Scanner(System.in);
		
        System.out.print("車の名前を入力してください: ");
        String name = stdIn.next();
        
        // 車の幅、高さ、長さ、初期燃料を設定
        int width = 1800;
        int height = 1400;
        int length = 4000;
        double fuel = 50.0;
        
        // 車を作成
        Car myCar = new Car(name, width, height, length, fuel);
        
        // 車のスペックを表示
        myCar.putSpec();
        
        // 初期所持金を設定
        double money = 10000.0; 	// 初期所持金（単位：円）
        double fuelPrice = 150.0; 	// 燃料1リットルの価格（単位：円）
        
        while (true) {
        	System.out.println("移動:1, 給油:2, 所持金の確認:3, 位置の確認:4, 終了:5");
        	System.out.print("上から選択してください：");
        	int choice = stdIn.nextInt();
        	
        	switch (choice) {
			case 1:
				// 移動
				System.out.print("移動するX方向の距離を入力してください: ");
				double dx = stdIn.nextDouble();
				System.out.print("移動するY方向の距離を入力してください: ");
				double dy = stdIn.nextDouble();

				if (myCar.move(dx, dy)) {
					System.out.println("移動に成功しました。");
				} else {
					System.out.println("燃料が不足しているため、移動できませんでした。");
				}

				// 現在位置と残りの燃料を表示
				System.out.println("現在位置: (" + myCar.getX() + ", " + myCar.getY() + ")");
				System.out.println("残り燃料: " + myCar.getFuel());
				break;

			case 2:
				// 給油
				System.out.print("給油する量を入力してください（リットル）: ");
				double fuelAmount = stdIn.nextDouble();
				double cost = fuelAmount * fuelPrice;

				if (cost <= money) {
					money -= cost;
					myCar.refuel(fuelAmount);
					System.out.println("給油のコスト: " + cost + "円");
					System.out.println("残りの所持金: " + money + "円");
				} else {
					System.out.println("所持金が不足しています。");
				}

				// 残りの燃料を表示
				System.out.println("残り燃料: " + myCar.getFuel());
				break;

			case 3:
				// 所持金の確認
				System.out.println("現在の所持金: " + money + "円");
				break;
				
			case 4:
				// 位置の確認
				System.out.println("現在位置: (" + myCar.getX() + ", " + myCar.getY() + ")");
	            System.out.println("残り燃料: " + myCar.getFuel());
	            break;

			case 5:
				// 終了
				System.out.println("プログラムを終了します。");
				stdIn.close();
				return;

			default:
				System.out.println("無効な選択です。");
				break;
		}

        }

	}

}
