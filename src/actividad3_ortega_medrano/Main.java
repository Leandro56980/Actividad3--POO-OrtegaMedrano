package actividad3_ortega_medrano;

public class Main {

	public static void main(String[] args) {
		//Persona con parametros
		
				Personas serVivo1 = new Personas( "Dulce", "Orellana", 17, 49088718, true);
			    //(String nombre, String apellidos, int edad, int numeroDni, boolean casado)
			
			    System.out.println("Datos de la persona:" + serVivo1.getNombre());
			    serVivo1.mostrarDatos();
			
			    System.out.println("---------------------------------");
			    
			    //Persona sin parametros
			    
			    Personas serVivo2 = new Personas();
			    
			    serVivo2.setNombre("Leandro");
			    serVivo2.setApellidos("Ortega");
			    serVivo2.setEdad(16);
			    serVivo2.setNumeroDni(49549978);
			    serVivo2.setCasado(true);
			    
			    System.out.println("Datos de la persona:"+  serVivo2.getNombre());
			    serVivo2.mostrarDatos();
			}
		}
