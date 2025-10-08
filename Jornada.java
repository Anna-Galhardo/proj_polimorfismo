package polimorfismo;

public class Jornada extends Funcionario{
	public Jornada (int id, String nome, String telefone, int matricula , String endereco) {
		super(id, nome, telefone, matricula, endereco);
	}
	@Override
	public double calcularSalario(double salarioSemanal , double diaTrabalho) {
		double desconto = 1400;
		return (salarioSemanal * diaTrabalho) - desconto;
	}

}
