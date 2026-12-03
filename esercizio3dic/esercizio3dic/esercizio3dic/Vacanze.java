package esercizio3dic;

public class Vacanze {
	public int [] giorniVacanze;
	public int anniDiServizio;
	
	public void setVacanze () {
		giorniVacanze = new int [4];
		
		giorniVacanze[0] = 10;
	    giorniVacanze[1] = 15;
	    giorniVacanze[2] = 20;
	    giorniVacanze[3] = 25;
	}
	public void mostraGiorniVacanze() {

	 if(anniDiServizio<0) {
		 System.out.println("valore non valido");
	 }
	 else {
		 System.out.println(
				 giorniVacanze[
				               anniDiServizio <1 ? 0 :
				            	   anniDiServizio <=3 ? 1 :
				            		   anniDiServizio <=5 ? 2 : 3
				            		   
				               ]);
	 }
	 }
	}
