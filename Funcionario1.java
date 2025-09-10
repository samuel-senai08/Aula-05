package DesafiosInterfaces;

public abstract class Funcionario1 {
		
	    protected long id;
	    protected String nome;
	    protected String departamento;
	    protected int matricula;
	    protected String endereco;
	    protected double salarioCalculado;
	    
	    public Funcionario1(long id, String nome, String departamento, int matricula, String endereco) {
	        this.id = id;
	        this.nome = nome;
	        this.departamento = departamento;
	        this.matricula = matricula;
	        this.endereco = endereco;
	    }
	    
	    public abstract void calculaSalario();
	    
	    public void exibirDados() {
	        System.out.println("DADOS DO FUNCIONÁRIO");
	        System.out.println("Nome do funcionario: " + nome);
	        System.out.println("Departamento do funcionario: " + departamento);
	        System.out.println("Salário do funcionario: " + String.format("%.2f", salarioCalculado));
	    }
	    
	    
	    public String getNome() {
	     return nome;
}
	    public void setNome(String nome) { this.nome = nome; }
	}

