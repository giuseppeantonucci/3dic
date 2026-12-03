package esercizio3dic;

import java.util.ArrayList;

	public class AttoriPreferiti {
	 public ArrayList<String> attori; 
	 
	public void setAttoriPreferiti () {
		attori = new ArrayList<String>();
		
	}
	public void stampaLista() {
		for (int i = 0; i < attori.size(); i++) {
			System.out.println("♥ " + attori.get(i));
		}
		
	}
}
	
