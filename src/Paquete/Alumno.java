package Paquete;
//@author Eder
//asadadadada

import java.util.Objects;

public class Alumno {

	public Alumno(int codAlumno, String dniAlumno, String nombre, String apellidos, double cuota, boolean becado,
			Curso cursoMatriculado) {
		super();
		this.codAlumno = codAlumno;
		this.dniAlumno = dniAlumno;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.cuota = cuota;
		this.becado = becado;
		this.cursoMatriculado = cursoMatriculado;
	}

	private int codAlumno;
	private String dniAlumno, nombre, apellidos;
	private double cuota;
	private boolean becado;
	Curso cursoMatriculado;
	
	public int getCodAlumno() {
		return codAlumno;
	}
	public void setCodAlumno(int codAlumno) {
		this.codAlumno = codAlumno;
	}
	public String getDniAlumno() {
		return dniAlumno;
	}
	public void setDniAlumno(String dniAlumno) {
		this.dniAlumno = dniAlumno;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellidos() {
		return apellidos;
	}
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}
	public double getCuota() {
		return cuota;
	}
	public void setCuota(double cuota) {
		this.cuota = cuota;
	}
	public boolean isBecado() {
		return becado;
	}
	public void setBecado(boolean becado) {
		this.becado = becado;
	}
	public Curso getCursoMatriculado() {
		return cursoMatriculado;
	}
	public void setCursoMatriculado(Curso cursoMatriculado) {
		this.cursoMatriculado = cursoMatriculado;
	}

@Override
public String toString() {
	return "Alumno [codAlumno=" + codAlumno + ", dniAlumno=" + dniAlumno + ", nombre=" + nombre + ", apellidos="
			+ apellidos + ", cuota=" + cuota + ", becado=" + becado + ", cursoMatriculado=" + cursoMatriculado
			+ "]";
}
@Override
public int hashCode() {
	return Objects.hash(apellidos, becado, codAlumno, cuota, cursoMatriculado, dniAlumno, nombre);
}
@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Alumno other = (Alumno) obj;
	return Objects.equals(apellidos, other.apellidos) && becado == other.becado && codAlumno == other.codAlumno
			&& Double.doubleToLongBits(cuota) == Double.doubleToLongBits(other.cuota)
			&& Objects.equals(cursoMatriculado, other.cursoMatriculado) && Objects.equals(dniAlumno, other.dniAlumno)
			&& Objects.equals(nombre, other.nombre);
}
}
