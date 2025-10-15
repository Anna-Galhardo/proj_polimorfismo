package polimorfismo;

public class PrincipalProfissional {

	public static void main(String[] args) {
		Medico medico = new Medico("CRM-RJ 112345", "Dra. Anne Nogueira", "Cardiologista", 500);
		System.out.println("------Médico------");
		System.out.println(medico.getNome());
		System.out.println(medico.getEspecialidade());
		System.out.println("R$" + medico.getValorConsulta());
		System.out.println("Agendado para: "+medico.agendarConsulta("10/01/26"));
		System.out.println("\n");
		
		Dentista dentista = new Dentista("CRO-SP 87654", "Dr. Felipe Andrade", "Implantodontia", 500);
		System.out.println("------Dentista------");
		System.out.println(dentista.getNome());
		System.out.println(dentista.getEspecialidade());
		System.out.println("R$" + dentista.getValorConsulta());
		System.out.println(dentista.agendarConsulta("23/04/26"));
		System.out.println("\n");
		
		Fisioterapeuta fisioterapeuta = new Fisioterapeuta("CREFITO-7 567890-F", "Fisioterapeuta Camila Souza", "Fisioterapia Neurológica", 400);
		System.out.println("------Fisioterapeuta------");
		System.out.println(fisioterapeuta.getNome());
		System.out.println(fisioterapeuta.getEspecialidade());
		System.out.println("R$"+fisioterapeuta.getValorConsulta());
		System.out.println(fisioterapeuta.agendarConsulta("16/12/25"));
		System.out.println("\n");
		
		

	}

}
