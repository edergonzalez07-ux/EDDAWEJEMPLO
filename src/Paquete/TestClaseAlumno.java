package Paquete;

public class TestClaseAlumno {

	public static void main(String[] args) {

		
		Alumno A1,A2,A3,A4;
		
		A1 = new Alumno(001, null, null, null, 0, false, null);
		A2 = new Alumno(0, null, null, null, 0, false, null);
		A3 = new Alumno(002,"237899879J","Jose","Juan", 67.89,true, null);
		A4 = A3;
		
		System.out.println(A3);
	}

}
