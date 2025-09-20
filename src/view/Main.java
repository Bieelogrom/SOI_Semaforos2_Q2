package view;

import java.util.ArrayList;

import controller.ThreadAeroporto;

public class Main {
	public static void main(String[] args) {

		ThreadAeroporto[] ta = new ThreadAeroporto[12];

		for(int i = 0; i < 12; i++) {
			ta[i] = new ThreadAeroporto(i);
			ta[i].start();
		}

		for (ThreadAeroporto aviao : ta) {
			try {
				aviao.join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		

		System.out.println("\n=== Ordem de decolagem ===");
		for (int i = 0; i < ThreadAeroporto.listaDeChegada.size(); i++) {
			System.out.println((i + 1) + "º lugar: Avião " + ThreadAeroporto.listaDeChegada.get(i));
		}
	}
}
