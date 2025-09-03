package Estrutura_ClasseAbstrata;

public class Obj_Veiculos {

	public static void main(String[] args) {
		
		System.out.println("---- FERRARI ----");
		Carros ferrari = new Carros("00000","F1","Vermelho",2023);
		ferrari.ligar();
		ferrari.acelerar();
		ferrari.frear();
		ferrari.virar();
		
		System.out.println("                ");
		
		System.out.println("---- ONIBUS ----");
		Onibus marcopolo = new Onibus("11111","XB1","Prata",2020);
		marcopolo.ligar();
		marcopolo.virar();
		marcopolo.acelerar();
		marcopolo.frear();
	}

}
