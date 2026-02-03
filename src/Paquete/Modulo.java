package Paquete;

import java.util.Objects;

public class Modulo {

		private int codModulo;
		private String nombreModulo;
		private int horas;
		public int getCodModulo() {
			return codModulo;
		}
		public void setCodModulo(int codModulo) {
			this.codModulo = codModulo;
		}
		public String getNombreModulo() {
			return nombreModulo;
		}
		public void setNombreModulo(String nombreModulo) {
			this.nombreModulo = nombreModulo;
		}
		public int getHoras() {
			return horas;
		}
		public void setHoras(int horas) {
			this.horas = horas;
		}
		public Modulo(int codModulo, String nombreModulo, int horas) {
			super();
			this.codModulo = codModulo;
			this.nombreModulo = nombreModulo;
			this.horas = horas;
		}
		@Override
		public int hashCode() {
			return Objects.hash(codModulo, horas, nombreModulo);
		}
		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			Modulo other = (Modulo) obj;
			return codModulo == other.codModulo && horas == other.horas
					&& Objects.equals(nombreModulo, other.nombreModulo);
		}
		@Override
		public String toString() {
			return "Modulo [codModulo=" + codModulo + ", nombreModulo=" + nombreModulo + ", horas=" + horas + "]";
		}
		
}
