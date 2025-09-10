package DesafiosInterfaces;

public class PrincipalVeiculos {
public static void main(String[] args) {
	
	Carros ferrari = new Carros();
	Onibus mercedes = new Onibus();
	
	ferrari.acelerar();
	ferrari.desligar();
	ferrari.engatar();
	ferrari.frear();
	System.out.println("-------------------");
	mercedes.acelerar();
	mercedes.desligar();
	mercedes.engatar();
	mercedes.frear();
	
	
	
}
}
