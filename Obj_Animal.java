package Estrutura_ClasseAbstrata;

public class Obj_Animal {

	public static void main(String[] args) {

		System.out.println("---- Azurie ----");
		Lobo lobo = new Lobo("Azurie", "macho", "Cinsento");
		lobo.caminhar();
		lobo.correr();
		lobo.emitirSom();
		lobo.dormir();

		System.out.println("                ");

		System.out.println("---- Scar ----");
		Leao leao = new Leao("Scar", "macho", "Leao Africano");
		leao.correr();
		leao.caminhar();
		leao.dormir();
		leao.emitirSom();
		
		System.out.println("                ");
		
		System.out.println("---- Shere Khan ----");
		Tigre tigre = new Tigre("Shere Khan", "macho", "Tigre-de-bengala");
		tigre.correr();
		tigre.caminhar();
		tigre.dormir();
		tigre.emitirSom();
		
		System.out.println("                ");
		
		System.out.println("---- Lua ----");
		Cachorro cachorro = new Cachorro("Lua", "femia", "Viralata");
		cachorro.correr();
		cachorro.caminhar();
		cachorro.dormir();
		cachorro.emitirSom();
		
		System.out.println("                ");
		
		System.out.println("---- Marie ----");
		Gato gato = new Gato("Marie", "femia", "Angorá Turca");
		gato.correr();
		gato.caminhar();
		gato.dormir();
		gato.emitirSom();
	}

}
