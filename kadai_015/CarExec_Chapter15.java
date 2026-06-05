package kadai_015;

public class CarExec_Chapter15 {
	// 内部データ
	private int gear = 1; // 1-5速のギア
	private int speed = 10; // ギアチェンジ後の速度

	public void changeGear(int afterGear) {
		System.out.println("ギア" + this.gear + "から" + afterGear + "に切り替えました");
		this.gear = afterGear;

		// ギアに応じた速度
		this.speed = switch (this.gear) {

		case 1 -> 10;
		case 2 -> 20;
		case 3 -> 30;
		case 4 -> 40;
		case 5 -> 50;
		default -> 10;
		};

	}

	public void run() {
		System.out.println("速度は時速" + this.speed + "kmです");
	}
}
