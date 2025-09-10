package DesafiosInterfaces;

	public class Horista1 extends Funcionario1 {
	    private double valorHora;
	    private int quantidadeHoras;
	    
	    public Horista1(long id, String nome, String departamento, int matricula, String endereco,
	                   double valorHora, int quantidadeHoras) {
	        super(id, nome, departamento, matricula, endereco);
	        this.valorHora = valorHora;
	        this.quantidadeHoras = quantidadeHoras;
	        calculaSalario();
	    }
	    
	   
	    public void calculaSalario() {
	        salarioCalculado = valorHora * quantidadeHoras;
	        System.out.println("Salário HORISTA calculado: " + String.format("%.2f", salarioCalculado));
	    }
	}


