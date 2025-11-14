package random;

import java.util.concurrent.ThreadLocalRandom;

public class Fregatazas extends Thread {
	private Cafeteria cafeteria;
	private boolean trabajar;

	public Fregatazas(Cafeteria cafeteria) {
		this.cafeteria = cafeteria;
		this.trabajar = true;
	}

	public void run() {
		while (trabajar) {
			try {
				Thread.sleep(500);
				cafeteria.limpiarTazas();
				if(!cafeteria.estadoTrabajar()) {
					trabajar=false;
				}
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
