package L;

public class Libro {
 String titulo;
String autor;
long isbn;

public String getTitulo() {
	return titulo;
}

 
public void setTitulo(String titulo) {
	if(titulo!=null &&! titulo.isEmpty()) {
	this.titulo = titulo;
	}else {}
}
public Libro( String titulo, String autor, long isbn) {
	this.titulo=titulo;
	this.autor=autor;
	this.isbn=isbn;
	
}
public void mostrarinfo() {
	System.out.println("titulo del libro " + titulo + " autor " + autor + " isbn "+ isbn);
}
}