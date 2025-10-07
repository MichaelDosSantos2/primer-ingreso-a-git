package L;

public class Socio {
	private Libro libro;
String nombre;
int dni;
public Socio(String nombre, int dni, Libro libro) {
	this.nombre=nombre;
	this.dni=dni;
	this.libro=libro;
}
	public void mostrarinfo(){
		System.out.println("Nombre del socio " + nombre + " DNI " + dni + " libro " + libro);
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		if(nombre!= null &&! nombre.isEmpty()) {
		this.nombre = nombre;
	}else {
	}
}
}