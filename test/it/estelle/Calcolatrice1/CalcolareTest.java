package it.estelle.Calcolatrice1;

import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.Test;

import it.estelle.Calcolatrice1.Calcolare;

class CalcolareTest {

	@Test
	public void inPutNonValido() {
		Calcolare calco= new Calcolare();
		assertFalse(calco.èUnNumero("hello"));
}

	@Test
	public void sommaNumeriInteri() {
		Calcolare calco= new Calcolare();
		assertEquals(6, calco.somma("4"," 2"));
		assertEquals(-4, calco.somma("-2", "-2"));
	}
	
	@Test
	public void sommaNumeriDecimale() {
		
		Calcolare calco= new Calcolare();
		assertEquals(5, calco.somma("2.5", "2.5") );
	}
	@Test
	public void sommaNumeriNonValidi() {
		Calcolare calco = new Calcolare();
		assertThrows(NumberFormatException.class,()-> calco.somma("hello", "1"), "somma non valida ");
		assertThrows(NumberFormatException.class,()-> calco.somma("1", "hello"), "somma non valida ");
		assertThrows(NumberFormatException.class,()-> calco.somma("hello", "world"), "somma non valida ");
		

	}
}
