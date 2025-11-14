package random;

import java.util.concurrent.ThreadLocalRandom;

public class Cafeteria {

	private int tazasLimpias;
	private int capsulasDisponibles;
	private int cafesParaHacer;
	private int cafesHechos;
	private boolean trabajar;
	private boolean primera;
	private boolean saltoLinea;

	public Cafeteria(int cafesParaHacer) {
		this.tazasLimpias = 3;
		this.capsulasDisponibles = 3;
		this.cafesParaHacer = cafesParaHacer;
		this.cafesHechos = 0;
		this.trabajar = true;
		this.primera = true;
		this.saltoLinea = true;
	}

	public synchronized void usarRecursos(String nombreBarista) {

		while (capsulasDisponibles == 0 || tazasLimpias == 0) {
			try {
				if (primera) {
					System.out.println(nombreBarista + " espera: no hay tazas o cápsulas");
					System.out.println();
					primera = false;
				}
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		if (trabajar) {
			saltoLinea = true;
			if (capsulasDisponibles != 0 && tazasLimpias != 0) {
				tazasLimpias--;
				capsulasDisponibles--;
				try {
					Thread.sleep(ThreadLocalRandom.current().nextInt(0, 1001));
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.out.println(nombreBarista + " ha preparado un café. Tazas: " + tazasLimpias + " | Cápsulas: "
						+ capsulasDisponibles);
				if (capsulasDisponibles != 0 && tazasLimpias != 0) {
					cafesHechos++;
				}
				notifyAll();

			}
			if (cafesHechos == cafesParaHacer) {
				System.out.println();
				finTrabajo();
			}
		}
	}

	public synchronized void reponerCapsulas() {
		while (capsulasDisponibles != 0) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		capsulasDisponibles = 5;
		primera = true;
		if (trabajar) {
			System.out.println("Reponedor: ¡Cápsulas repuestas! Total cápsulas: " + capsulasDisponibles);
		}
		if (saltoLinea) {
			saltoLinea = false;
		} else {
			System.out.println();
		}
		notifyAll();

	}

	public synchronized void limpiarTazas() {
		while (tazasLimpias != 0) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		tazasLimpias = 5;
		primera = true;
		if (trabajar) {
			System.out.println("Fregatazas: ¡Tazas limpias y listas! Total tazas: " + tazasLimpias);
		}
		if (saltoLinea) {
			saltoLinea = false;
		} else {
			System.out.println();
		}
		notifyAll();
	}

	public int verCafesTotales() {
		return cafesHechos;
	}

	public void finTrabajo() {
		trabajar = false;
		tazasLimpias = 0;
		capsulasDisponibles = 0;
	}

	public boolean estadoTrabajar() {
		return trabajar;
	}
}
