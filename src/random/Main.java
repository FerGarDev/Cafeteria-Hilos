package random;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		Cafeteria cafeteria = new Cafeteria(10);

		Reponedor reponedor = new Reponedor(cafeteria);
		Fregatazas fregatazas = new Fregatazas(cafeteria);

		ArrayList<Barista> trabajadores = new ArrayList<>();

		for (int i = 0; i < 5; i++) {
			trabajadores.add(new Barista("Barista " + (i + 1), cafeteria));
			trabajadores.get(i).start();
		}

		reponedor.start();
		fregatazas.start();

		for (int i = 0; i < 5; i++) {
			try {
				trabajadores.get(i).join();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

		try {
			reponedor.join();
			fregatazas.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Se han preparado " + cafeteria.verCafesTotales() + " cafés en total.");
		System.out.println("La cafetería Java & Beans cierra por hoy. ¡Buen trabajo, equipo!");

	}

}
