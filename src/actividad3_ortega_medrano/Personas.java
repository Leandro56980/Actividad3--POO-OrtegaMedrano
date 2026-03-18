package actividad3_ortega_medrano;

public class Personas {

	String nombre;
	String apellidos;

	int edad;
	int dni;

	boolean casado;

	// Constructor vacio
	public Personas() {

	}

	public Personas(String nombre, String apellidos, int edad, int dni, boolean casado) {
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.edad = edad;
		this.dni = dni;
		this.casado = casado;
	}

	// SETTERS Y GETTERS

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

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public int getNumeroDni() {
		return dni;
	}

	public void setNumeroDni(int numeroDni) {
		this.dni = numeroDni;
	}

	public boolean isCasado() {
		return casado;
	}

	public void setCasado(boolean casado) {
		this.casado = casado;
	}

	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", apellidos=" + apellidos + ", edad=" + edad +", dni=" + dni + ", casado="
				+ casado + "]";
	}

	public void mostrarDatos() {
		System.out.println(toString());

	}
}
