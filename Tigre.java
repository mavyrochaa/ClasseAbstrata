package Estrutura_ClasseAbstrata;

public class Tigre extends Animal {

	public Tigre(String nome, String sexo, String raca) {
		super(nome, sexo, raca);
	}
	@Override
	public void dormir() {
		System.out.println("O Tigre esta dormindo");
	}
	@Override
	public void caminhar() {
		System.out.println("O Tigre esta caminhando");
	}
	@Override
	public void correr() {
		System.out.println("O Tigre esta correndo");
	}
	@Override
	public void emitirSom() {
		System.out.println("O Tigre esta rugindo");
	}
}
