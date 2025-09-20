package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class ThreadAeroporto extends Thread {
	private int idAviao;
	private String pista;
	private Random rnd = new Random();
	
	private static Semaphore semArea = new Semaphore(2);
	private static Semaphore semPistaNorte = new Semaphore(1);
	private static Semaphore semPistaSul = new Semaphore(1);
	private static Semaphore semLista = new Semaphore(1);
	
	public static List<Integer> listaDeChegada = new ArrayList<>();
	
	public ThreadAeroporto(int idAviao) {
		this.idAviao = idAviao;
		this.pista = rnd.nextBoolean() ? "norte" : "sul";
	}

	@Override
	public void run() {
		try {
			semArea.acquire();
			System.out.println("O avião "+ idAviao +" entrou na área de decolagem.");
			
			if(pista.equals("norte")) {
				semPistaNorte.acquire();
				executarProcedimento();
				semPistaNorte.release();
			}else {
				semPistaSul.acquire();
				executarProcedimento();
				semPistaSul.release();
			}
			
			semLista.acquire();
			listaDeChegada.add(idAviao);
			semLista.release();
		}catch(Exception e) {
			String msg = e.getMessage();
			System.err.println(msg);
		}finally {
			semArea.release();
		}
	}


	private void executarProcedimento() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("O avião "+ idAviao +" está na pista "+ pista);
		fase("manobra",300,700);
		fase("taxiar",500,1000);
		fase("decolagem",600,800);
		fase("manobra",300,800);	
		System.out.println("O avião "+ idAviao +" concluiu a decolagem na pista "+ pista);
	}


	private void fase(String fase, int min, int max) throws Exception {
		int tempo = min + rnd.nextInt(max);
		System.out.println("O avião "+ idAviao +" está na fase de "+ fase +" e ele vai ficar por "+ tempo);
		Thread.sleep(tempo);
	}
	
	
}
