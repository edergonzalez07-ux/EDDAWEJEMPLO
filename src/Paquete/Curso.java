package Paquete;

public class Curso {
	private int codCurso;
	private String descripcion;
	private boolean subenciando;
	
	public Curso(int codCurso, String descripcion, boolean subenciando) {
		super();
		this.codCurso = codCurso;
		this.descripcion = descripcion;
		this.subenciando = subenciando;
	}


	public int getCodCurso() {
		return codCurso;
	}

	public void setCodCurso(int codCurso) {
		this.codCurso = codCurso;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public boolean isSubenciando() {
		return subenciando;
	}

	public void setSubenciando(boolean subenciando) {
		this.subenciando = subenciando;
	}
}
