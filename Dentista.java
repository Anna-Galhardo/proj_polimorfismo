package polimorfismo;

public class Dentista extends ProfissionalSaude{
	public Dentista(String cro, String nome, String especialidade, int valorConsulta) {
		super(nome, especialidade, valorConsulta);
	}
	@Override
	public String agendarConsulta(String dataConsulta) {
		return dataConsulta;
	}
}

