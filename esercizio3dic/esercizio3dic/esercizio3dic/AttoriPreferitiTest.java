package esercizio3dic;

public class AttoriPreferitiTest {

	public static void main(String[] args) {
		
		AttoriPreferiti mieiAttori = new AttoriPreferiti();
		mieiAttori.setAttoriPreferiti();
		
		mieiAttori.attori.add("Jessica Lange");
		mieiAttori.attori.add("Jim Carrie");
		mieiAttori.attori.add("Leonardo diCaprio");
		mieiAttori.attori.add("Sarah Paulson");
		
		mieiAttori.stampaLista();
		
		System.out.println();
		
		mieiAttori.attori.remove(1);

		mieiAttori.attori.add(3, "Jim Carrey");

		mieiAttori.stampaLista();
		
	}

}
