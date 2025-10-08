package polimorfismo;

public class PrincipalFunc {

	public static void main(String[] args) {
		Horista horista = new Horista(30,"Lucas", "(15)9352-3727",2345,"rua Virginia");
		System.out.println("------Horista------");
		System.out.println(horista.calcularSalario(1000, 24));
		
		Jornada jornada = new Jornada(11, "Celine", "(11)9933-5432", 4567, "rua dos Bobos");
		System.out.println("------Jornada------");
		System.out.println(jornada.calcularSalario(7, 2000));
		
		ConsultorPj consultorPj = new ConsultorPj (83, "João", "(15)9384-6343", 9262, "rua Morango");
		System.out.println("------ConsultorPj------");
		System.out.println(consultorPj.calcularSalario(12000, 2000));
	}

}
