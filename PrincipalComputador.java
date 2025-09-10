package DesafiosInterfaces;

public class PrincipalComputador {
public static void main(String[] args) { 
		
		Gamer computador1 = new Gamer();
		Home computador2 = new Home();
		
		System.out.println("COMPUTADOR GAMER:");
		computador1.ligar();
		computador1.reiniciar();
		computador1.desligar();
		computador1.carregandoSistema();
		System.out.println("--------------------------------------------------");
		System.out.println("COMPUTADOR HOME:");
		computador2.ligar();
		computador2.reiniciar();
		computador2.desligar();
		computador2.carregandoSistema();

		}

		

}

