package polimorfismo;

public class Fisioterapeuta extends ProfissionalSaude{
	public Fisioterapeuta(String crefito, String nome, String especialidade, int valorConsulta) {
		super(nome, especialidade, valorConsulta);
	}
	@Override
	public String agendarConsulta(String dataConsulta) {
		return dataConsulta;
	}
}

