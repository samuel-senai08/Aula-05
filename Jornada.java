package DesafiosInterfaces;

	public class Jornada extends Funcionario1 {
	    private double salarioHora;
	    private int horasTrabalhadasDiarias;
	    private int diasTrabalhados;
	    
	    public Jornada(long id, String nome, String departamento, int matricula, String endereco,
	                   double salarioHora, int horasTrabalhadasDiarias, int diasTrabalhados) {
	        super(id, nome, departamento, matricula, endereco);
	        this.salarioHora = salarioHora;
	        this.horasTrabalhadasDiarias = horasTrabalhadasDiarias;
	        this.diasTrabalhados = diasTrabalhados;
	        calculaSalario();
	    }
	    
	    public void calculaSalario() {
	        salarioCalculado = salarioHora * horasTrabalhadasDiarias * diasTrabalhados;
	        System.out.println("Salário calculado: " + String.format("%.2f", salarioCalculado));
}
	}
