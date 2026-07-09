package other;

public class normal {
	public static void main(String arg[]) {
		System.out.println(max(12, 13));
		System.out.println("OK");
	}

	public static int max(int a, int b) {
		int c = a > b ? a : b;
		return c;
	}

	public static int min(int a, int b) {
		return a < b ? a : b;
	}
}