package random;

import java.util.concurrent.ThreadLocalRandom;

public class Barista extends Thread {
	private String nombre;
	private Cafeteria cafeteria;
	private boolean trabajar = true;

	public Barista(String nombre, Cafeteria cafeteria) {
		this.nombre = nombre;
		this.cafeteria = cafeteria;
	}

	public void run() {
		while (cafeteria.estadoTrabajar()) {
			cafeteria.usarRecursos(nombre);
			try {
				Thread.sleep(ThreadLocalRandom.current().nextInt(0, 1001));
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

}
