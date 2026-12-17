package jex.utils.wait;

public final class JexWait {
	public static void congelar(int milisegundos) {
		try {
			Thread.sleep(milisegundos);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}
