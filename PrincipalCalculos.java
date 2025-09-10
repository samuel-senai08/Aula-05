package DesafiosInterfaces;

public class PrincipalCalculos {

	public static void main(String[] args) {
        Calculando calculo1 = new Calculando();

        System.out.println("Soma: " + calculo1.somar(20, 8));
        System.out.println("Subtração: " + calculo1.sub(97, 47));
        System.out.println("Multiplicação: " + calculo1.mult(36, 3));
        System.out.println("Divisão: " + calculo1.div(4, 1));
        System.out.println("Exponenciação: " + calculo1.exp(6, 5));
}
}
