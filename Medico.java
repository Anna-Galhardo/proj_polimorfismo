package polimorfismo;

public class Medico extends ProfissionalSaude{
	public Medico(String crm, String nome, String especialidade, int valorConsulta) {
		super(nome, especialidade, valorConsulta);
	}
	@Override
	public String agendarConsulta(String dataConsulta) {
		return dataConsulta;
	}
}