package L;

public class Main {

	public static void main(String[] args) {
		Socio cliente =new Socio("pepe ",21456987, null);
		Libro libro= new Libro( "la mazana", "juan pelotas",64747737378288l);
		cliente.mostrarinfo();
		libro.mostrarinfo();
		prestamo presta = new prestamo(4, 23, cliente);
		presta.mastrarInfo();// revisar metodo
	}

}
