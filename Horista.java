package polimorfismo;

public class Horista extends Funcionario{
	
	public Horista (int id, String nome, String telefone, int matricula , String endereco) {
		super(id, nome, telefone, matricula, endereco);
	}
	@Override
	public double calcularSalario(double salarioHora, double horasTrabalho) {
		double desconto = 1400;
		return (salarioHora * horasTrabalho) - desconto;
	}

}
