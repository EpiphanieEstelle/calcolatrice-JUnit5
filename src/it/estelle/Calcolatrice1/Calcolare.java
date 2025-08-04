package it.estelle.Calcolatrice1;

public class Calcolare {
	
	public boolean ËUnNumero(String input) {
		try {
			double num=Double.parseDouble(input);
			return true;
		}catch (NumberFormatException e) {
			System.out.println("input non valido , deve essere un numero");
			return false;
		}
		
	}
	
	public double somma(String a , String b) {
		double som= 0;
		if(!ËUnNumero(a)|| (!ËUnNumero(b))) {
			throw new NumberFormatException("Somma non valida ");
		}
		return (Double.parseDouble(a)+Double.parseDouble(b));
	}

}


