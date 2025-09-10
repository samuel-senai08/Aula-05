package DesafiosInterfaces;

public class FuncionarioPrincipal {
		
	    public static void main(String[] args) {
	        System.out.println("FUNCIONÁRIOS:");
	        System.out.println();
	        
	        Jornada funcJornada = new Jornada(1234, "Adriana Nalesso", "TI", 1234123, "Rua 1, 124", 50.0, 8, 22);
	        Horista1 funcHorista = new Horista1(5678, "Samuel Bonifacio", "Suporte", 9898324, "Av. 2, 099", 35.0, 200);
	        PessoaJuridica funcPJ = new PessoaJuridica(4798, "Maria Luiza", "Consultoria", 2024003, "Rua 3, 012", 12000.0, 1800.0);
	        
	        System.out.println();
	        funcJornada.exibirDados();
	        System.out.println();
	        funcHorista.exibirDados();
	        System.out.println();
	        funcPJ.exibirDados();
}
}
