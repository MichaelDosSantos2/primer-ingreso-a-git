package L;
public class prestamo {
	Socio socio;
int fechaInicio;
int fechaFin;
public prestamo(int fechaInicio, int fechaFin, Socio socio) {
	this.fechaInicio=fechaInicio;
	this.fechaFin=fechaFin;
	this.socio=socio;
	
}
public void mastrarInfo() {
	System.out.println("fecha de inicio " + fechaInicio + " fecha de entrega " + fechaFin);
System.out.println("nombre del socio " +  socio.nombre);
}
}
