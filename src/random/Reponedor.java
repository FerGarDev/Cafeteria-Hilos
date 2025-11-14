package random;

import random.Cafeteria;

public class Reponedor extends Thread {
	private Cafeteria cafeteria;
	private boolean trabajar;

	public Reponedor(Cafeteria cafeteria) {
		this.cafeteria = cafeteria;
		this.trabajar = true;
	}

	public void run() {
		while (trabajar) {
			try {
				Thread.sleep(500);
				cafeteria.reponerCapsulas();
				if (!cafeteria.estadoTrabajar()) {
					trabajar = false;
				}
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
